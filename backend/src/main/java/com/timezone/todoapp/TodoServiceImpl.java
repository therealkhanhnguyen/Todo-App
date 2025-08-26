package com.timezone.todoapp;

import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TodoServiceImpl implements TodoService{
    private final TodoRepository repo;

    public TodoServiceImpl(TodoRepository repo) {
        this.repo = repo;
    }

    private TodoResponse toDto(Todo t){
        return new TodoResponse(t.getId(), t.getTitle(), t.getDone(), t.getCreatedAt());
    }

    @Override
    public List<Todo> findAll() {
        return repo.findAll();
    }

    @Override
    public TodoResponse create(TodoRequest req) {
        Todo t = new Todo();
        t.setTitle(req.getTitle());                              // <-- copy from request
        t.setDone(req.getDone() != null ? req.getDone() : false);
        t = repo.save(t);                                        // <-- save to get generated id
        return toDto(t);                                         // <-- return saved entity as DTO
    }

    @Override
    public TodoResponse findById(Long id) {
        Todo t = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Todo not found: " + id));
        return toDto(t);
    }

    @Override
    public TodoResponse update(Long id, TodoRequest rep) {
        Todo t = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Todo not found: " + id));
        t.setTitle(rep.getTitle());
        t.setDone(rep.getDone() != null ? rep.getDone() : false);
        return toDto(repo.save(t));
    }

    @Override
    public TodoResponse patchDone(Long id, Boolean done) {
        Todo t = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Todo not found: " + id));
        t.setDone(done);
        return toDto(repo.save(t));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
