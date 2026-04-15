package com.taskmanager.controller;

import com.taskmanager.repository.TaskRepository;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Контролер видалення задачі — обробляє GET /deleteTask?id={id}.
 * Видаляє задачу з репозиторію за ідентифікатором.
 */
@WebServlet("/deleteTask")
public class DeleteTaskController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String idParam = req.getParameter("id");

        if (idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                TaskRepository.delete(id);
            } catch (NumberFormatException e) {
                // якщо некоректний параметр то ігноруємо
            }
        }

        resp.sendRedirect(req.getContextPath() + "/tasks");
    }
}
