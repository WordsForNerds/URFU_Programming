package ru.arkhipov.FactoryEmployeeService.service;


import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import ru.arkhipov.FactoryEmployeeService.dto.UserDto;

import ru.arkhipov.FactoryEmployeeService.entity.Role;
import ru.arkhipov.FactoryEmployeeService.entity.User;

import ru.arkhipov.FactoryEmployeeService.repository.RoleRepository;
import ru.arkhipov.FactoryEmployeeService.repository.UserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email}")
    private String adminEmail;

    public UserServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void saveUser(UserDto userDto) {

        User user = new User();

        user.setName(userDto.getFirstName() + " " + userDto.getLastName());
        user.setEmail(userDto.getEmail());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        Role role = getOrCreateRole("ROLE_READ_ONLY");

        user.getRoles().add(role);

        userRepository.save(user);
    }

    @Override
    public User findUserByEmail(String email) {

        return userRepository.findByEmail(email);
    }

    @Override
    public List<UserDto> findAllUsers() {

        return userRepository.findAll().stream()
                .map(this::mapToUserDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public String changeRole(Long userId, String roleName, String currentAdminEmail) {

        if (!Set.of("READ_ONLY", "USER", "ADMIN").contains(roleName)) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid role.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));

        if (user.getEmail().equalsIgnoreCase(adminEmail)
                || user.getEmail().equals(currentAdminEmail)) {

            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "This account is protected.");
        }

        Role role = getOrCreateRole("ROLE_" + roleName);

        user.getRoles().clear();
        user.getRoles().add(role);

        userRepository.save(user);

        return user.getEmail();
    }

    private UserDto mapToUserDto(User user) {

        UserDto userDto = new UserDto();

        String[] parts = user.getName().split(" ", 2);

        userDto.setId(user.getId());
        userDto.setFirstName(parts[0]);
        userDto.setLastName(parts.length > 1 ? parts[1] : "");
        userDto.setEmail(user.getEmail());

        userDto.setRole(getRoleName(user));

        userDto.setProtectedAccount(user.getEmail().equalsIgnoreCase(adminEmail));

        return userDto;
    }

    private String getRoleName(User user) {

        if (user.getRoles().stream()
                .anyMatch(role -> role.getName().equals("ROLE_ADMIN"))) {

            return "ADMIN";
        }

        if (user.getRoles().stream()
                .anyMatch(role -> role.getName().equals("ROLE_USER"))) {

            return "USER";
        }

        if (user.getRoles().stream()
                .anyMatch(role -> role.getName().equals("ROLE_READ_ONLY"))) {

            return "READ_ONLY";
        }

        return "UNKNOWN";
    }

    private Role getOrCreateRole(String roleName) {

        Role role = roleRepository.findByName(roleName);

        if (role == null) {

            role = new Role();

            role.setName(roleName);

            role = roleRepository.save(role);
        }

        return role;
    }

}
