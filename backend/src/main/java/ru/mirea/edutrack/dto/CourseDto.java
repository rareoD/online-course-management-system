package ru.mirea.edutrack.dto;

/**
 * Объект передачи данных учебного курса.
 *
 * Используется для передачи информации о курсе между серверной частью
 * и пользовательским интерфейсом информационной системы EduTrack.
 */
public class CourseDto {

    private Long id;
    private String title;
    private String description;
    private String status;

    /**
     * Пустой конструктор необходим для работы Spring и сериализации данных.
     */
    public CourseDto() {
    }

    /**
     * Создаёт объект учебного курса.
     *
     * @param id идентификатор курса
     * @param title название курса
     * @param description описание курса
     * @param status статус курса
     */
    public CourseDto(Long id, String title, String description, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    /**
     * Возвращает идентификатор курса.
     *
     * @return идентификатор курса
     */
    public Long getId() {
        return id;
    }

    /**
     * Устанавливает идентификатор курса.
     *
     * @param id идентификатор курса
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Возвращает название курса.
     *
     * @return название курса
     */
    public String getTitle() {
        return title;
    }

    /**
     * Устанавливает название курса.
     *
     * @param title название курса
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Возвращает описание курса.
     *
     * @return описание курса
     */
    public String getDescription() {
        return description;
    }

    /**
     * Устанавливает описание курса.
     *
     * @param description описание курса
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Возвращает статус курса.
     *
     * @return статус курса
     */
    public String getStatus() {
        return status;
    }

    /**
     * Устанавливает статус курса.
     *
     * @param status статус курса
     */
    public void setStatus(String status) {
        this.status = status;
    }
}