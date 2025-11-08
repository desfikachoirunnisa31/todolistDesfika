package com.informatika.todolistdesfika.model;

public class Todo {
    private int id;
    private String title;
    private String description;
    private int is_done;

    // setter (untuk mempermudah)
    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setIs_done(int is_done) { this.is_done = is_done; }

    // getter
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getIs_done() { return is_done; }
}
