package org.spring.example.todosystem.mapper;


import org.mapstruct.*;
import org.spring.example.todosystem.dto.TodoCreateDTO;
import org.spring.example.todosystem.dto.TodoDTO;
import org.spring.example.todosystem.model.Todo;

@Mapper(componentModel = "spring")
public interface TodoMapper {
    TodoDTO toDto(Todo todo);
    Todo toEntity(TodoCreateDTO todoCreateDTO);
}
