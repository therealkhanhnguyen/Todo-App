package com.timezone.todoapp;

import java.util.List;

public interface TodoService {
    List<Todo> findAll();
    TodoResponse findById(Long id);
    TodoResponse create(TodoRequest rep);
    TodoResponse update(Long id, TodoRequest rep);
    TodoResponse patchDone(Long id, Boolean done);
    void delete(Long id);
}
