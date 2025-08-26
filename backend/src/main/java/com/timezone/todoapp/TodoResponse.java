package com.timezone.todoapp;

import java.time.LocalDateTime;

public class TodoResponse {
    private Long id;
    private String title;
    private Boolean done;
    private LocalDateTime createdAt;

    public TodoResponse(Long id, String title, Boolean done, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.done = done;
        this.createdAt = createdAt;
    }

//    public TodoResponse(LocalDateTime createdAt, Boolean done, Long id, String title) {
//        this(id, title, done, createdAt);
//    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Boolean getDone() {
        return done;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
