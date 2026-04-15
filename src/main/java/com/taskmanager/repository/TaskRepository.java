package com.taskmanager.repository;

import com.taskmanager.model.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Репозиторій задач — проміжний шар між контролером та моделлю.
 * Зберігає колекцію задач у пам'яті (in-memory).
 * У продакшн-середовищі замінюється реалізацією з базою даних.
 */
public class TaskRepository {

    /** Лічильник для генерації унікальних ідентифікаторів */
    private static final AtomicInteger idSequence = new AtomicInteger(3);

    /** In-memory сховище задач */
    private static final List<Task> tasks = new ArrayList<>();

    // Початкові дані
    static {
        tasks.add(new Task(1, "Study MVC pattern"));
        tasks.add(new Task(2, "Create JSP interface"));
    }

    /**
     * Повертає копію списку всіх задач.
     */
    public static List<Task> findAll() {
        return tasks;
    }

    /**
     * Повертає відфільтрований список задач за статусом.
     *
     * @param filter "completed" — лише виконані, "active" — лише активні, інше — всі
     */
    public static List<Task> findByFilter(String filter) {
        if ("completed".equals(filter)) {
            return tasks.stream()
                    .filter(Task::isCompleted)
                    .toList();
        } else if ("active".equals(filter)) {
            return tasks.stream()
                    .filter(t -> !t.isCompleted())
                    .toList();
        }
        return tasks;
    }

    /**
     * Додає нову задачу до колекції.
     * Ідентифікатор генерується автоматично.
     *
     * @param title назва задачі
     */
    public static void add(String title) {
        tasks.add(new Task(idSequence.getAndIncrement(), title));
    }

    /**
     * Позначає задачу як виконану за її ідентифікатором.
     *
     * @param id ідентифікатор задачі
     */
    public static void markCompleted(int id) {
        tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .ifPresent(t -> t.setCompleted(true));
    }

    /**
     * Видаляє задачу зі списку за її ідентифікатором.
     *
     * @param id ідентифікатор задачі
     */
    public static void delete(int id) {
        tasks.removeIf(t -> t.getId() == id);
    }
}
