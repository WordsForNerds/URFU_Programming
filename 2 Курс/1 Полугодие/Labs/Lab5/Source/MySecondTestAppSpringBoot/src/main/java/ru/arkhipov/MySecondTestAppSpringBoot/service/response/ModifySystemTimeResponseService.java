package ru.arkhipov.MySecondTestAppSpringBoot.service.response;


import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;

import ru.arkhipov.MySecondTestAppSpringBoot.model.Response;
import ru.arkhipov.MySecondTestAppSpringBoot.util.DateTimeUtil;

import java.util.Date;


@Slf4j
@Service
@Qualifier("ModifySystemTimeResponseService")
public class ModifySystemTimeResponseService
        implements ModifyResponseService {

    @Override
    public Response modify(Response response) {

        log.info("Системное время до изменения: {}",
                response.getSystemTime());

        response.setSystemTime(
                DateTimeUtil.getCustomFormat().format(new Date()));

        log.info("Системное время после изменения: {}",
                response.getSystemTime());

        return response;
    }

}