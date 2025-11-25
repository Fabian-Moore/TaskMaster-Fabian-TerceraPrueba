package com.example.taskmaster;

public class Task {
    private int id;              // <- CODIGO en la BD
    private String title;        // <- NOMBRE
    private String description;  // <- DESCRIPCION
    private boolean completed;

    // Constructor que usaremos con datos desde la BD
    public Task(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = false;
    }

    // Constructor antiguo, por si lo usas en otra parte
    public Task(String title, String description) {
        this(-1, title, description);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
