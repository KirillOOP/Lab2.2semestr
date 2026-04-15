package com.taskmanager.controller;

import com.taskmanager.model.Task;
import com.taskmanager.repository.TaskRepository;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * Головний контролер — обробляє GET /tasks.
 * Отримує список задач із репозиторію (з урахуванням фільтра),
 * передає його у представлення tasks.jsp.
 */
@WebServlet("/tasks")
public class TaskController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String filter = req.getParameter("filter");

        // Отримати відфільтрований список задач
        List<Task> tasks = TaskRepository.findByFilter(filter);

        // Передати дані у представлення через атрибути запиту
        req.setAttribute("tasks", tasks);
        req.setAttribute("currentFilter", filter != null ? filter : "all");

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/tasks.jsp");
        dispatcher.forward(req, resp);
    }
}
