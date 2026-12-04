package ru.arkhipov.MySecondTestAppSpringBoot.service.request;


import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;

import lombok.extern.slf4j.Slf4j;

import ru.arkhipov.MySecondTestAppSpringBoot.model.Request;
import ru.arkhipov.MySecondTestAppSpringBoot.model.Systems;


@Slf4j
@Service
@Qualifier("ModifySystemNameRequestService")
public class ModifySystemNameRequestService
        implements ModifyRequestService {

    @Override
    public void modify(Request request) {

        log.info("Запрос до изменения: {}", request);

        request.setSystemName(Systems.CRM);

        log.info("Запрос после изменения: {}", request);
    }

}