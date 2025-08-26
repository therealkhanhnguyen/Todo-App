package com.timezone.todoapp;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "http://localhost:4200")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) { this.service = service; }

    @GetMapping
    public List<Todo> getAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public TodoResponse getOne(@PathVariable Long id){
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<TodoResponse> create(@Valid @RequestBody TodoRequest rep){
        return ResponseEntity.ok(service.create(rep));
    }

    @PutMapping("/{id}")
    public TodoResponse update(@PathVariable Long id,@RequestParam boolean done){
        return service.patchDone(id, done);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Optional: PATCH to flip done only (handy in UI)
    @PatchMapping("/{id}/done")
    public TodoResponse setDone(@PathVariable Long id, @RequestParam boolean done) {
        return service.patchDone(id, done);
    }
}
