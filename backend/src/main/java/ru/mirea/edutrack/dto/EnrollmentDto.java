package ru.mirea.edutrack.dto;

import java.time.LocalDateTime;

/**
 * Объект передачи данных о записи студента на курс.
 *
 * Используется для отображения информации о том,
 * какой студент записан на какой курс и в каком статусе находится запись.
 */
public class EnrollmentDto {

    private Long id;
    private Long userId;
    private Long courseId;
    private LocalDateTime enrolledAt;
    private String status;

    /**
     * Пустой конструктор необходим для работы Spring и сериализации данных.
     */
    public EnrollmentDto() {
    }

    /**
     * Создаёт объект записи студента на курс.
     *
     * @param id идентификатор записи
     * @param userId идентификатор студента
     * @param courseId идентификатор курса
     * @param enrolledAt дата и время записи
     * @param status статус записи
     */
    public EnrollmentDto(Long id, Long userId, Long courseId, LocalDateTime enrolledAt, String status) {
        this.id = id;
        this.userId = userId;
        this.courseId = courseId;
        this.enrolledAt = enrolledAt;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public LocalDateTime getEnrolledAt() {
        return enrolledAt;
    }

    public String getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public void setEnrolledAt(LocalDateTime enrolledAt) {
        this.enrolledAt = enrolledAt;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}