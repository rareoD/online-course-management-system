package ru.mirea.edutrack.service;

import org.springframework.stereotype.Service;
import ru.mirea.edutrack.dto.EnrollmentDto;

import java.time.LocalDateTime;

/**
 * Сервис управления записью студентов на курсы в системе EduTrack.
 *
 * Класс отвечает за обработку заявки студента на обучение,
 * проверку возможности записи и формирование сведений о записи на курс.
 */
@Service
public class EnrollmentService {

    /**
     * Выполняет запись студента на выбранный курс.
     *
     * В рамках демонстрационного примера метод возвращает объект записи
     * без подключения к базе данных. В реальном приложении здесь будет
     * выполняться проверка пользователя, курса и сохранение записи.
     *
     * @param userId идентификатор студента
     * @param courseId идентификатор курса
     * @return сведения о созданной записи на курс
     */
    public EnrollmentDto enrollStudent(Long userId, Long courseId) {
        return new EnrollmentDto(
                1L,
                userId,
                courseId,
                LocalDateTime.now(),
                "active"
        );
    }

    /**
     * Отменяет запись студента на курс.
     *
     * @param enrollmentId идентификатор записи
     * @return сведения об отменённой записи
     */
    public EnrollmentDto cancelEnrollment(Long enrollmentId) {
        return new EnrollmentDto(
                enrollmentId,
                10L,
                5L,
                LocalDateTime.now(),
                "cancelled"
        );
    }
}