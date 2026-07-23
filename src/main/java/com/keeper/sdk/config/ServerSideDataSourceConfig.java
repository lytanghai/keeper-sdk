package com.keeper.sdk.config;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        entityManagerFactoryRef = "serversideEntityManagerFactory",
        transactionManagerRef = "serversideTransactionManager",
        basePackages = {"com.keeper.sdk.serverside.repository"})
public class ServerSideDataSourceConfig {

    @Bean
    @ConfigurationProperties("serverside.datasource")
    public DataSourceProperties serversideDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @ConfigurationProperties("serverside.datasource.hikari")
    public DataSource serversideDataSource(
            @Qualifier("serversideDataSourceProperties") DataSourceProperties dataSourceProperties,
            com.keeper.sdk.config.ConfigurationProperties properties) {
        log.info("username: {}", properties.getServerSideUsername());
        log.info("password: {}", properties.getServerSidePassword());
        dataSourceProperties.setUsername(properties.getServerSideUsername());
        dataSourceProperties.setPassword(properties.getServerSidePassword());
        return dataSourceProperties
                .initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean serversideEntityManagerFactory(
            EntityManagerFactoryBuilder builder, @Qualifier("serversideDataSource") DataSource dataSource) {
        Map<String, String> properties = new HashMap<>();
        properties.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        return builder.dataSource(dataSource)
                .packages("com.keeper.sdk.serverside.model")
                .persistenceUnit("serversideEntityManager")
                .properties(properties)
                .build();
    }

    @Bean
    public PlatformTransactionManager serversideTransactionManager(
            @Qualifier("serversideEntityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}
