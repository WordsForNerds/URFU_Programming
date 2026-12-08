package ru.arkhipov.MyWebSecurityService.service;


import java.util.List;

import ru.arkhipov.MyWebSecurityService.dto.UserDto;
import ru.arkhipov.MyWebSecurityService.entity.User;


public interface UserService {

    void saveUser(UserDto userDto);

    User findUserByEmail(String email);

    List<UserDto> findAllUsers();

}