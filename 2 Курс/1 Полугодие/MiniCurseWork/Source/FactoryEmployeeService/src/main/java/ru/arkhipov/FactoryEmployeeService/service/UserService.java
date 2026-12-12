package ru.arkhipov.FactoryEmployeeService.service;


import java.util.List;

import ru.arkhipov.FactoryEmployeeService.dto.UserDto;
import ru.arkhipov.FactoryEmployeeService.entity.User;


public interface UserService {

    void saveUser(UserDto userDto);

    User findUserByEmail(String email);

    List<UserDto> findAllUsers();

    String changeRole(Long userId, String roleName, String currentAdminEmail);

}
