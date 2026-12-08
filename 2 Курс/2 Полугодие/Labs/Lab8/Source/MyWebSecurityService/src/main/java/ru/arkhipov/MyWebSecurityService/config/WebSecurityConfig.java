// WebSecurityConfig — класс конфигурации Spring Security, который отвечает
//  за безопасность веб-приложения: настраивает хеширование паролей,
//  вход и выход из аккаунта, а также определяет, к каким страницам
//  пользователь имеет доступ в зависимости от его роли

package ru.arkhipov.MyWebSecurityService.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity; // Импортирует класс, позволяющий настраивать правила доступа к страницам, механизмы входа и выхода из аккаунта
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity; // Позволяет использовать аннотацию @EnableWebSecurity, которая включает механизм веб-безопасности Spring Security
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Импортирует класс, реализующий хеширование и проверку паролей с использованием алгоритма BCrypt
import org.springframework.security.crypto.password.PasswordEncoder; // Импортирует интерфейс, описывающий методы хеширования и проверки паролей. Класс BCryptPasswordEncoder реализует этот интерфейс
import org.springframework.security.web.SecurityFilterChain; // Импортирует интерфейс, представляющий цепочку фильтров безопасности, через которую проходят HTTP-запросы пользователей


@Configuration
@EnableWebSecurity // Включаем механизм веб-безопасности Spring Security
public class WebSecurityConfig {

    @Bean // Сообщает Spring, что объект, возвращаемый данным методом, необходимо поместить в контейнер Spring, чтобы впоследствии использовать его в других классах через внедрение зависимостей
    public static PasswordEncoder passwordEncoder() { // Метод предназначен для хеширования и проверки паролей. Таким образом нам не нужно самостоятельно создавать объект для хеширования внутри сервиса

        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception { // Метод, который настраивает правила безопасности веб-приложения

        http
                .authorizeHttpRequests(auth -> auth                                     // Настраивает права доступа к HTTP-запросам
                        .requestMatchers("/", "/index", "/register/**").permitAll()     // Указывает адреса, для которых устанавливаются правила
                        .requestMatchers("/users").hasRole("ADMIN")                     // <.requestMatchers("/users")> — указываем адрес, для которого устанавливаем правило доступа. Разрешаем доступ только пользователям, обладающим ролью ROLE_ADMIN
                        .anyRequest().authenticated()                                   // Все остальные запросы <anyRequest()>, Требуют входа в аккаунт <authenticated()>
                )
                .formLogin(form -> form                 // Настраивает вход через HTML-форму
                        .loginPage("/login")            // Указывает адрес страницы входа
                        .loginProcessingUrl("/login")   // Указывает адрес, на который отправляются данные для аутентификации
                        .defaultSuccessUrl("/users")    // Указывает страницу перехода по умолчанию после успешного входа
                        .permitAll()                    // Разрешает открывать страницу входа и отправлять данные для аутентификации всем пользователям, даже тем, кто ещё не вошёл в аккаунт
                )
                .logout(logout -> logout        // Начинаем настройку механизма выхода из аккаунта
                        .logoutUrl("/logout")   // Указываем адрес, на который необходимо отправить запрос для выхода из аккаунта  
                        .permitAll()            // Разрешаем всем обращаться к адресу выхода
                );

        return http.build();
    }
    // SecurityFilterChain — цепочка фильтров, проверяющих входящие HTTP-запросы
    // HttpSecurity http — объект, предоставляемый Spring для настройки безопасности
    // throws Exception — указывает, что метод может выбрасывать исключения

}