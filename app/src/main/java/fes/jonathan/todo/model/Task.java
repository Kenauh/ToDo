package fes.jonathan.todo.model;

public class Task {
    private int id;
    private String title;
    private boolean completed;

    public Task(String title) {
        this.title = title;
        this.completed = false;
    }

    public Task(int id, String title, boolean completed) {
        this.id = id;
        this.title = title;
        this.completed = completed;
    }

    public int getId()               { return id; }
    public void setId(int id)        { this.id = id; }
    public String getTitle()         { return title; }
    public void setTitle(String t)   { this.title = t; }
    public boolean isCompleted()     { return completed; }
    public void setCompleted(boolean c) { this.completed = c; }
}