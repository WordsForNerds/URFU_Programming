package ru.arkhipov.MySecondTestAppSpringBoot.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.client.RestClient;
import org.springframework.http.MediaType;

import lombok.extern.slf4j.Slf4j;

import ru.arkhipov.MySecondTestAppSpringBoot.model.Request;

@Slf4j
@Service
@Qualifier("ModifySourceRequestService")
public class ModifySourceRequestService implements ModifyRequestService {

    @Override
    public void modify(Request request) {

        log.info("Запрос до изменения: {}", request);

        request.setSource("Service 1 Modified");

        log.info("Запрос после изменения: {}", request);

        RestClient.create()
                .post()
                .uri("http://localhost:8084/feedback")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }
}