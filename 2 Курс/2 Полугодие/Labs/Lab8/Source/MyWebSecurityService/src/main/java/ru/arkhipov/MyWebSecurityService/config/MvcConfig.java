// Класс, который при запуске приложения настраивает маршрут,
//  связывающий главный адрес приложения "/" со страницей index.html

package ru.arkhipov.MyWebSecurityService.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry; // Импортирует класс, предназначенный для регистрации маршрутов и связывания URL-адресов с отображаемыми страницами
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer; // Импортирует интерфейс, который предоставляет методы для дополнительной настройки Spring MVC. Именно его мы и используем


@Configuration // Сообщаем Spring, что данный класс содержит настройки приложения
public class MvcConfig implements WebMvcConfigurer { // Реализуем интерфейс, который позволяет дополнительно настраивать работу Spring MVC

    public void addViewControllers(ViewControllerRegistry registry) { // Переопределяем метод, предназначенный для регистрации простых маршрутов веб-приложения

        registry.addViewController("/").setViewName("index"); // Указываем, что при переходе на главный адрес нашего приложения необходимо отображать страницу index.html
    }

}

// Мы создаём класс конфигурации, который настраивает соответствие между URL-адресом и HTML-страницей
// 1. При запуске приложения Spring обнаруживает аннотацию @Configuration и создаёт объект класса MvcConfig
// 2. Spring MVC вызывает метод addViewControllers() и передаёт в него объект ViewControllerRegistry, предназначенный для регистрации маршрутов
// 3. Мы регистрируем маршрут: registry.addViewController("/").setViewName("index");
// Теперь при переходе на http://localhost:8080/ Spring MVC будет отображать страницу index.html