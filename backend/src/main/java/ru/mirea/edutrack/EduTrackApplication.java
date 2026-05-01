package ru.mirea.edutrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Главный класс запуска backend-части информационной системы EduTrack.
 *
 * Класс используется для запуска демонстрационного Spring Boot-приложения.
 */
@SpringBootApplication
public class EduTrackApplication {

    /**
     * Точка входа в приложение.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        SpringApplication.run(EduTrackApplication.class, args);
    }
}