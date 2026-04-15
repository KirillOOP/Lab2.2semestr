package com.taskmanager.model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private int id;
    private String name;
    private List<Task> tasks;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.tasks = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Task> getTasks() { return tasks; }

    public void addTask(Task task) {
        this.tasks.add(task);
        task.setOwner(this);
    }
}