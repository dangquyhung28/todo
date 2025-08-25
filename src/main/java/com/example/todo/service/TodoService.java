package com.example.todo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;

@Service
public class TodoService {

	private final TodoRepository todoRepository;

	public TodoService(TodoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}

	public List<Todo> handleGetTodo() {
		return this.todoRepository.findAll();
	}

	public Todo getTodoById(Long id) {
		Optional<Todo> todoOptional = this.todoRepository.findById(id);
		return todoOptional.isPresent() ? todoOptional.get() : null;
	}

	public Todo handleCreateTodo(Todo todo) {
		Todo createdTodo = this.todoRepository.save(todo);
		return createdTodo;
	}
}
