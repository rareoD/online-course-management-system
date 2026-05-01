package ru.mirea.edutrack.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.mirea.edutrack.dto.EnrollmentDto;
import ru.mirea.edutrack.service.EnrollmentService;

/**
 * Контроллер для управления записью студентов на курсы.
 *
 * Данный контроллер предоставляет демонстрационные REST-методы
 * для записи студента на курс и отмены записи.
 */
@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    /**
     * Создаёт контроллер записи на курс.
     *
     * @param enrollmentService сервис управления записями студентов
     */
    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    /**
     * Выполняет запись студента на выбранный курс.
     *
     * @param courseId идентификатор курса
     * @param userId идентификатор студента
     * @return сведения о созданной записи
     */
    @PostMapping("/{courseId}")
    public EnrollmentDto enrollStudent(
            @PathVariable Long courseId,
            @RequestParam Long userId
    ) {
        return enrollmentService.enrollStudent(userId, courseId);
    }

    /**
     * Отменяет запись студента на курс.
     *
     * @param enrollmentId идентификатор записи
     * @return сведения об отменённой записи
     */
    @PostMapping("/{enrollmentId}/cancel")
    public EnrollmentDto cancelEnrollment(@PathVariable Long enrollmentId) {
        return enrollmentService.cancelEnrollment(enrollmentId);
    }
}