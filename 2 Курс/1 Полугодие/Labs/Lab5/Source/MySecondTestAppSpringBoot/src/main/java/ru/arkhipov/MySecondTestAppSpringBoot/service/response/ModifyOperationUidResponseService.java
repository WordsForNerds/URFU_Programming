package ru.arkhipov.MySecondTestAppSpringBoot.service.response;


import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;

import ru.arkhipov.MySecondTestAppSpringBoot.model.Response;

import java.util.UUID;


@Slf4j
@Service
@Qualifier("ModifyOperationUidResponseService")
public class ModifyOperationUidResponseService
        implements ModifyResponseService {

    @Override
    public Response modify(Response response) {

        log.info("operationUid до изменения: {}",
                response.getOperationUid());

        UUID uuid = UUID.randomUUID();

        response.setOperationUid(uuid.toString());

        log.info("operationUid после изменения: {}",
                response.getOperationUid());

        return response;
    }

}