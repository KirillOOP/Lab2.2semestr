package com.taskmanager.controller;

import com.taskmanager.repository.TaskRepository;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Контролер завершення задачі — обробляє GET /completeTask?id={id}.
 * Знаходить задачу за ідентифікатором та позначає її як виконану.
 */
@WebServlet("/completeTask")
public class CompleteTaskController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String idParam = req.getParameter("id");

        if (idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                TaskRepository.markCompleted(id);
            } catch (NumberFormatException e) {
                // якщо некоректний параметр то ігноруємо і переходимо до списку
            }
        }

        resp.sendRedirect(req.getContextPath() + "/tasks");
    }
}
