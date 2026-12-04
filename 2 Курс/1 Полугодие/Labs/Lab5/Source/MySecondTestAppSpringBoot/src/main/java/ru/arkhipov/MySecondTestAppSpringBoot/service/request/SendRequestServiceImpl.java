package ru.arkhipov.MySecondTestAppSpringBoot.service.request;


import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.http.MediaType;

import lombok.extern.slf4j.Slf4j;

import ru.arkhipov.MySecondTestAppSpringBoot.model.Request;


@Slf4j
@Service
public class SendRequestServiceImpl implements SendRequestService {

    @Override
    public void send(Request request) {

        log.info("Отправляем запрос второму сервису: {}", request);

        RestClient.create()
                .post()
                .uri("http://localhost:8084/feedback")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .toBodilessEntity();

        log.info("Запрос успешно отправлен второму сервису");
    }
    
}