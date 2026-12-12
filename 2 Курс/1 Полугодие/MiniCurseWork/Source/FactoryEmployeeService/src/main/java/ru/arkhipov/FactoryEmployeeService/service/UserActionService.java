package ru.arkhipov.FactoryEmployeeService.service;


import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import ru.arkhipov.FactoryEmployeeService.entity.UserAction;
import ru.arkhipov.FactoryEmployeeService.repository.UserActionRepository;

import java.time.LocalDateTime;
import java.util.List;


@Slf4j
@Service
public class UserActionService {

    private final UserActionRepository userActionRepository;

    public UserActionService(UserActionRepository userActionRepository) {

        this.userActionRepository = userActionRepository;
    }

    public void record(String username, String action, String description) {

        UserAction userAction = new UserAction();

        userAction.setUsername(username);
        userAction.setAction(action);
        userAction.setDescription(description);
        userAction.setTimestamp(LocalDateTime.now());

        userActionRepository.save(userAction);

        log.info("User: {} | Action: {} | Description: {}", username, action, description);
    }

    public List<UserAction> findAll() {

        return userActionRepository.findAllByOrderByTimestampDesc();
    }

}
