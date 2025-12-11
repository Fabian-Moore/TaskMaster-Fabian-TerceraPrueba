package com.example.taskmaster;

public class Task {
    private String id;          // ID del documento en Firestore
    private String title;
    private String description;
    private boolean completed;

    // 🔹 Constructor vacío requerido por Firestore
    public Task() {
    }

    // 🔹 Constructor original que usaba Firestore (sin id)
    public Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.completed = false;
    }

    // 🔹 NUEVO: constructor de compatibilidad para DBHelper (id int)
    public Task(int id, String title, String description) {
        this.id = String.valueOf(id);  // convertimos el int a String
        this.title = title;
        this.description = description;
        this.completed = false;
    }

    // Getters y setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
