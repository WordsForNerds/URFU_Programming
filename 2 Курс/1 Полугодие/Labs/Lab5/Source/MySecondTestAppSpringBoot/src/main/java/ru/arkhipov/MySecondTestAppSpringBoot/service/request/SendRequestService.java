package ru.arkhipov.MySecondTestAppSpringBoot.service.request;


import ru.arkhipov.MySecondTestAppSpringBoot.model.Request;


public interface SendRequestService {

    void send(Request request);
    
}