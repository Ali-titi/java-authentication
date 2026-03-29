package org.spring.example.todosystem.service;



import org.spring.example.todosystem.dto.TodoCreateDTO;
import org.spring.example.todosystem.dto.TodoDTO;
import org.spring.example.todosystem.exception.ResourceNotFoundException;
import org.spring.example.todosystem.mapper.TodoMapper;
import org.spring.example.todosystem.model.Todo;
import org.spring.example.todosystem.repository.TodoRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class TodoService {
    private final TodoRepository repository;
    private final TodoMapper mapper;

    public TodoService(TodoRepository repository, TodoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<TodoDTO> getAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public TodoDTO getOne(Long id) {
        Todo todo = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found"));
        return mapper.toDto(todo);
    }

    public TodoDTO create(TodoCreateDTO dto) {
        Todo todo = mapper.toEntity(dto);
        return mapper.toDto(repository.save(todo));
    }

    public TodoDTO update(Long id, TodoCreateDTO dto) {
        Todo existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found"));
        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        return mapper.toDto(repository.save(existing));
    }

    public void delete(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found"));
        repository.deleteById(id);
    }
}
