package org.spring.example.todosystem.controller;


import org.spring.example.todosystem.dto.TodoCreateDTO;
import org.spring.example.todosystem.dto.TodoDTO;
import org.spring.example.todosystem.service.TodoService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @GetMapping
    public List<TodoDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TodoDTO getOne(@PathVariable Long id) {
        return service.getOne(id);
    }

    @PostMapping
    public TodoDTO create(@Valid @RequestBody TodoCreateDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public TodoDTO update(@PathVariable Long id, @Valid @RequestBody TodoCreateDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
