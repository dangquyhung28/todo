package com.example.todo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo.entity.Todo;
import com.example.todo.service.TodoService;

@RestController
public class TodoController {

	private final TodoService todoService;

	public TodoController(TodoService todoService) {
		this.todoService = todoService;
	}

	// get all
	@GetMapping("/todos")
	public ResponseEntity<List<Todo>> getTodos() {
		List<Todo> listTodo = this.todoService.handleGetTodo();
		return ResponseEntity.ok().body(listTodo);
	}

	@GetMapping("/todos/{id}")
	public ResponseEntity<Todo> getTodoById(@PathVariable Long id) {
		Todo todoData = this.todoService.getTodoById(id);
		return ResponseEntity.ok().body(todoData);
	}

	@PostMapping("/todos")
	public ResponseEntity<Todo> createTodo(@RequestBody Todo input) {
		Todo newTodo = this.todoService.handleCreateTodo(input);

		return ResponseEntity.status(HttpStatus.CREATED).body(newTodo);
	}
}
