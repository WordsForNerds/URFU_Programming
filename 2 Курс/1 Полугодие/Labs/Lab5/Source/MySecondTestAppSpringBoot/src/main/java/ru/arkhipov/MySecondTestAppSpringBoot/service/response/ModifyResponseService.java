package ru.arkhipov.MySecondTestAppSpringBoot.service.response;


import org.springframework.stereotype.Service;
import ru.arkhipov.MySecondTestAppSpringBoot.model.Response;


@Service
public interface ModifyResponseService {

    Response modify(Response response);

}