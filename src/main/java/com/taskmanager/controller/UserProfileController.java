package com.taskmanager.controller;

import com.taskmanager.model.Task;
import com.taskmanager.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/userProfile")
public class UserProfileController extends HttpServlet {

    private User getMockUser(int id) {
        User user = new User(id, "Студент Варіант 8");
        user.addTask(new Task(1, "Розробити модель User"));
        Task completedTask = new Task(2, "Вивчити сервлети");
        completedTask.setCompleted(true);
        user.addTask(completedTask);
        return user;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int userId = 1;
        if (req.getParameter("id") != null) {
            userId = Integer.parseInt(req.getParameter("id"));
        }

        User user = getMockUser(userId);
        long totalTasks = user.getTasks().size();
        long completedTasks = user.getTasks().stream().filter(Task::isCompleted).count();

        req.setAttribute("user", user);
        req.setAttribute("totalTasks", totalTasks);
        req.setAttribute("completedTasks", completedTasks);

        RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/profile.jsp");
        dispatcher.forward(req, resp);
    }
}