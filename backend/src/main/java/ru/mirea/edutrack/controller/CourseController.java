package ru.mirea.edutrack.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.mirea.edutrack.dto.CourseDto;

import java.util.Arrays;
import java.util.List;

/**
 * Контроллер для управления учебными курсами в информационной системе EduTrack.
 *
 * Данный класс демонстрирует структуру REST API, предназначенного для
 * просмотра каталога курсов, получения информации о выбранном курсе,
 * создания новых учебных материалов и публикации курса.
 */
@RestController
@RequestMapping("/api/courses")
public class CourseController {

    /**;;
     * Возвращает список доступных учебных курсов.
     *
     * Метод используется студентом при открытии каталога курсов.
     * В реальной реализации данные будут получаться из базы данных.
     *
     * @return список доступных курсов
     */
    @GetMapping
    public List<CourseDto> getCourses() {
        return Arrays.asList(
                new CourseDto(1L, "Основы Java", "Курс для начинающих", "published"),
                new CourseDto(2L, "Веб-разработка", "Курс по созданию сайтов", "published"),
                new CourseDto(3L, "Аналитика данных", "Курс по основам анализа данных", "draft")
        );
    }

    /**
     * Возвращает сведения о выбранном курсе.
     *
     * @param courseId идентификатор курса
     * @return информация о выбранном курсе
     */
    @GetMapping("/{courseId}")
    public CourseDto getCourseById(@PathVariable Long courseId) {
        return new CourseDto(
                courseId,
                "Основы Java",
                "Демонстрационный курс по основам программирования",
                "published"
        );
    }

    /**
     * Создаёт новый учебный курс.
     *
     * В реальном приложении данный метод будет доступен преподавателю
     * или администратору системы.
     *
     * @param courseDto данные создаваемого курса
     * @return созданный курс
     */
    @PostMapping
    public CourseDto createCourse(@RequestBody CourseDto courseDto) {
        return courseDto;
    }

    /**
     * Публикует курс и делает его доступным студентам.
     *
     * @param courseId идентификатор публикуемого курса
     * @return сведения об опубликованном курсе
     */
    @PostMapping("/{courseId}/publish")
    public CourseDto publishCourse(@PathVariable Long courseId) {
        return new CourseDto(
                courseId,
                "Основы Java",
                "Курс опубликован и доступен студентам",
                "published"
        );
    }
}