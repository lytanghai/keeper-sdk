package com.keeper.sdk.controller;

import com.keeper.sdk.dto.request.EventRequest;
import com.keeper.sdk.dto.response.ResponseBuilder;
import com.keeper.sdk.service.EventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/app")
@RequiredArgsConstructor
@Slf4j
public class HomeController {

    private final EventService eventService;

    @PostMapping("/trigger-txn")
    public ResponseEntity<Mono<ResponseBuilder>> jibJibMissionEventTrigger(@RequestBody EventRequest eventRequest) {
        log.info("incoming request to mlops {}", eventRequest);
        return new ResponseEntity<>(
                eventService.JibJibMissionEventTrigger(eventRequest), HttpStatus.OK
        );
    }

}
