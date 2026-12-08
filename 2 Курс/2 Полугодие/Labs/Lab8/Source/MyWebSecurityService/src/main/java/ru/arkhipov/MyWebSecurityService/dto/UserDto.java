// UserDto — класс, предназначенный для временного хранения и передачи
// данных пользователя между различными частями приложения.
// Используется для проверки данных при регистрации пользователя,
// а также для передачи данных пользователя на веб-страницу

package ru.arkhipov.MyWebSecurityService.dto;


// Это импорты аннотаций из библиотеки Jakarta Validation, предназначенной для проверки корректности данных
import jakarta.validation.constraints.Email; // Позволяет проверять, соответствует ли введённое значение формату электронной почты
import jakarta.validation.constraints.NotEmpty; // Проверяет, чтобы поле не было пустым и не содержало null

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;   


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserDto {

    private Long id;

    @NotEmpty
    private String firstName;

    @NotEmpty
    private String lastName;

    @NotEmpty(message = "Email should not be empty") // Если поле пустое, то выдаст такое сообщение (Проверка происходит при запуске механизма валидации)
    @Email
    private String email;

    @NotEmpty(message = "Password should not be empty")
    private String password;

}