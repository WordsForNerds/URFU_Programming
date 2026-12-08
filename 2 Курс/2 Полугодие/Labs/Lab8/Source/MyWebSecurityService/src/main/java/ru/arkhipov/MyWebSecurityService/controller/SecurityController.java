// Контроллер, отвечающий за отображение страниц входа,
//  регистрацию новых пользователей, проверку введённых данных
//  и отображение списка зарегистрированных пользователей.

package ru.arkhipov.MyWebSecurityService.controller;


import jakarta.validation.Valid; // Позволяет использовать аннотацию @Valid из библиотеки Jakarta Validation, которая запускает проверку данных объекта

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Импортирует интерфейс, позволяющий передавать данные из контроллера в HTML-шаблон
import org.springframework.validation.BindingResult; // Импортирует интерфейс, позволяющий получать информацию об ошибках, возникших при заполнении и валидации данных формы
import org.springframework.web.bind.annotation.GetMapping; // Позволяет использовать аннотацию @GetMapping, которая связывает входящий GET-запрос с определённым методом контроллера
import org.springframework.web.bind.annotation.ModelAttribute; // Позволяет использовать аннотацию @ModelAttribute, которая в нашем случае связывает данные, полученные из HTML-формы, с полями Java-объекта
import org.springframework.web.bind.annotation.PostMapping; // Позволяет использовать аннотацию @PostMapping, которая связывает входящий POST-запрос с определённым методом контроллера

import java.util.List;

import ru.arkhipov.MyWebSecurityService.dto.UserDto;
import ru.arkhipov.MyWebSecurityService.entity.User;
import ru.arkhipov.MyWebSecurityService.service.UserService;


@Controller
public class SecurityController {

    private UserService userService;

    // Получаем объект сервиса из контейнера Spring
    public SecurityController(UserService userService) {

        this.userService = userService;

    }
    // Конструктор контроллера, в который Spring автоматически передаёт объект
    // класса UserServiceImpl, реализующего интерфейс UserService.
    // Сохраняем ссылку на полученный объект в поле класса,
    // чтобы использовать методы сервиса внутри контроллера.

    // Отображение главной страницы
    @GetMapping("/index")
    public String home() {

        return "index"; // Возвращаем название HTML-шаблона index.html, который Spring MVC должен отобразить пользователю

    }

    // Отображение страницы входа в аккаунт
    @GetMapping("/login")
    public String login() {

        return "login";

    }

    // Отображение формы регистрации пользователя
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {

        UserDto user = new UserDto(); // Создаём объект, содержащий поля имени, фамилии, электронной почты и пароля

        model.addAttribute("user", user); // Помещаем объект UserDto в Model под названием "user", чтобы Thymeleaf мог использовать его при формировании страницы
                                          //  Spring сам предоставляет нам объект Model. Мы добавляем в него необходимые данные,
                                          //  а Spring после завершения метода передаёт этот объект вместе с названием шаблона в Thymeleaf
        return "register"; 

    }

    // Получение, проверка и сохранение данных нового пользователя
    @PostMapping("/register/save")
    public String registration(@Valid @ModelAttribute("user") UserDto userDto,
                               BindingResult result, // Параметр метода типа BindingResult, который Spring автоматически передаёт в наш метод. В объекте result хранятся ошибки, возникшие при проверке данных пользователя
                               Model model) {

        // Проверяем, существует ли пользователь с такой электронной почтой
        User existingUser = userService.findUserByEmail(userDto.getEmail());

        if (existingUser != null && existingUser.getEmail() != null // Проверяем, существует ли пользователь в базе данных, а также является ли его электронная почта непустой              
                && !existingUser.getEmail().isEmpty()) {

            result.rejectValue("email", null, // Метод rejectValue() позволяет вручную добавить ошибку в объект BindingResult, если введённые пользователем данные не подходят
                    "На этот адрес электронной почты уже зарегистрирована учетная запись.");

        }

        if (result.hasErrors()) { // Метод hasErrors() проверяет, содержит ли объект BindingResult result хотя бы одну ошибку

            model.addAttribute("user", userDto); // Передаём объект UserDto с ранее введёнными данными обратно в HTML-шаблон, чтобы пользователю не пришлось заново заполнять всю форму

            return "register"; // При наличии ошибок возвращаем пользователя на страницу регистрации

        }

        // Передаём данные пользователя сервису для сохранения
        userService.saveUser(userDto);

        return "redirect:/register?success";

    }

    // Получение списка зарегистрированных пользователей и передача его на страницу users.html для отображения
    @GetMapping("/users") // Когда пользователь переходит по адресу http://localhost:8080/users, Spring вызывает данный метод
    public String users(Model model) { // По сути, объект Model служит посредником для передачи данных из Java-кода на HTML-страницу

        List<UserDto> users = userService.findAllUsers(); // Вызываем ранее созданный метод сервиса, который получает всех пользователей из базы данных, 
                                                          //  преобразует их в объекты UserDto и возвращает список

        model.addAttribute("users", users); // Добавляем список пользователей в объект model
        // "users" — название, по которому мы сможем обратиться к списку внутри HTML-страницы
        // users — непосредственно сам список пользователей

        return "users";

    }
    // Как это работет
    // 1. Когда ты заходишь на сайт по адресу: http://localhost:8080/users Браузер отправляет HTTP GET-запрос на сервер
    // 2. Spring MVC получает этот запрос и находит соответствующий метод контроллера: @GetMapping("/users")
    // 3. Spring самостоятельно вызывает этот метод, поэтому именно Spring и получает результат его выполнения — строку "users"
    // 4. Метод передаёт название шаблона и Model в Thymeleaf
    // 5. Потом Находит users.html и заполняет его данными
    // 6. После чего браузер на свой запрос получает готовую HTML-страницу в HTTP-ответе

}