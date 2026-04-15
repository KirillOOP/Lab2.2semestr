package com.taskmanager.controller;

import com.taskmanager.repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Контролер додавання задачі — обробляє POST /addTask.
 * Зчитує назву задачі з параметрів запиту, додає до репозиторію
 * та перенаправляє користувача на список задач.
 */
@WebServlet("/addTask")
public class AddTaskController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String title = req.getParameter("title");

        // валідація без додавання порожніх задач
        if (title != null && !title.trim().isEmpty()) {
            TaskRepository.add(title.trim());
        }

        resp.sendRedirect(req.getContextPath() + "/tasks");
    }
}
