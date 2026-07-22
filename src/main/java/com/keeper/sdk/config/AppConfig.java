package com.keeper.sdk.config;

import io.micrometer.context.ContextRegistry;
import io.micrometer.context.ContextSnapshotFactory;
import org.springframework.boot.autoconfigure.task.TaskExecutionProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

@Configuration
public class AppConfig {

    //config


    @Bean
    public ContextRegistry contextRegistry() {
        return ContextRegistry.getInstance();
    }

    @Bean(name = "taskExecutor")
    public Executor taskExecutor(ContextRegistry contextRegistry, TaskExecutionProperties properties) {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        TaskExecutionProperties.Pool pool = properties.getPool();

        executor.setCorePoolSize(pool.getCoreSize());
        executor.setMaxPoolSize(pool.getMaxSize());
        executor.setQueueCapacity(pool.getQueueCapacity());
        executor.setKeepAliveSeconds((int) pool.getKeepAlive().toSeconds());
        executor.setAllowCoreThreadTimeOut(pool.isAllowCoreThreadTimeout());
        executor.setThreadNamePrefix(properties.getThreadNamePrefix());
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        executor.setTaskDecorator(runnable -> ContextSnapshotFactory.builder().contextRegistry(contextRegistry).build()
                .captureAll().wrap(runnable));
        executor.initialize();

        return executor;
    }
}
