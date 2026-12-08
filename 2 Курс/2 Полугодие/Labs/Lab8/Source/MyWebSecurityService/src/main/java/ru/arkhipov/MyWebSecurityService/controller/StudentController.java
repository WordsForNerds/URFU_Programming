// Контроллер, отвечающий за отображение списка студентов,
// добавление, редактирование и удаление студентов из базы данных.

package ru.arkhipov.MyWebSecurityService.controller;


import lombok.extern.slf4j.Slf4j; // Позволяет использовать аннотацию @Slf4j, которая автоматически создаёт объект log для записи сообщений в логи приложения

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping; // Связывает метод контроллера с GET-запросом
import org.springframework.web.bind.annotation.ModelAttribute; // Позволяет записывать данные из HTML-формы в поля Java-объекта
import org.springframework.web.bind.annotation.PostMapping; // Связывает метод контроллера с POST-запросом
import org.springframework.web.bind.annotation.RequestParam; // Позволяет получать параметры HTTP-запроса, например ID студента
import org.springframework.web.servlet.ModelAndView; // 	Позволяет одновременно передавать данные и название HTML-шаблона для отображения

import java.util.Optional; // 	Контейнер, который может содержать объект или быть пустым, если объект не найден

import ru.arkhipov.MyWebSecurityService.entity.Student;
import ru.arkhipov.MyWebSecurityService.repository.StudentRepository;


@Slf4j
@Controller
public class StudentController {

    private final StudentRepository studentRepository;

    // Через конструктор получаем объект репозитория из контейнера Spring
    public StudentController(StudentRepository studentRepository) {

        this.studentRepository = studentRepository;

    }

    // Получаем список всех студентов и передаём его на HTML-страницу
    @GetMapping("/list")
    public ModelAndView getAllStudents() { // При переходе на адрес /list Spring MVC автоматически вызывает метод getAllStudents()

        log.info("/list -> connection"); // Выводим в консоль сообщение о том, что пользователь обратился к адресу /list

        ModelAndView mav = new ModelAndView("list-students"); // Создаём объект mav и указываем, что необходимо отобразить HTML-шаблон list-students.html

        mav.addObject("students", studentRepository.findAll()); // <"students", studentRepository.findAll()> получаем список всех студентов из базы данных

        return mav;

    }

    // Открываем форму добавления нового студента
    @GetMapping("/addStudentForm")
    public ModelAndView addStudentForm() {

        ModelAndView mav = new ModelAndView("add-student-form"); // Указываем HTML-шаблон формы добавления студента

        Student student = new Student(); // Создаём пустой объект студента

        mav.addObject("student", student); // Передаём объект студента для связывания с полями HTML-формы

        return mav; // Возвращаем Spring MVC название шаблона и данные для его заполнения

    }

    // Сохраняем нового или отредактированного студента в базе данных
    @PostMapping("/saveStudent")
    public String saveStudent(@ModelAttribute Student student) {

        studentRepository.save(student);

        return "redirect:/list";

    }

    // Получаем студента по его ID и открываем форму редактирования
    @GetMapping("/showUpdateForm")
    public ModelAndView showUpdateForm(@RequestParam Long studentId) {

        ModelAndView mav = new ModelAndView("add-student-form");

        Optional<Student> optionalStudent = studentRepository.findById(studentId); // Optional<Student> optionalStudent = studentRepository.findById(studentId)

        Student student = new Student(); // Student student = new Student()

        if (optionalStudent.isPresent()) { // Проверяем, найден ли студент

            student = optionalStudent.get();

        }

        mav.addObject("student", student); // Передаём объект студента в HTML-шаблон. Thymeleaf автоматически заполнит поля формы его данными

        return mav;

    }

    // Удаляем студента по его ID и возвращаемся к списку студентов
    @PostMapping("/deleteStudent")
    public String deleteStudent(@RequestParam Long studentId) { // Передаём сюда Id студента, которого хотим удалить

        studentRepository.deleteById(studentId); // Вызываем готовый метод Spring Data JPA для удаления студента из базы данных по его ID

        return "redirect:/list";

    }
    // Spring автоматически передаёт в конструктор объект, реализующий
    // интерфейс StudentRepository, который наследует готовые методы JpaRepository
    // для добавления, удаления, редактирования и получения записей из базы данных.
    // Сохраняем ссылку на этот объект в поле класса, чтобы использовать
    // его методы внутри контроллера.

}