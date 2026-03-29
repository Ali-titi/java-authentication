package org.spring.example.todosystem.repository;


import org.spring.example.todosystem.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TodoRepository extends JpaRepository<Todo, Long> {}