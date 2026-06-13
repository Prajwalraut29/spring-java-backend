package com.example.todoapp.service;

import com.example.todoapp.dto.CreateTodoRequest;
import com.example.todoapp.model.Todo;
import com.example.todoapp.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class TodoService {
 
    private final TodoRepository repository;
    
    public TodoService(TodoRepository repository){
        this.repository = repository;
    }

    public List<Todo> getAllTodos(){
        return repository.findAll();
    }

    public List<Todo> getTodosByUser(long userId){
        return repository.findByUserId(userId);
    }

    public void createTodo(CreateTodoRequest request){
        String title = request.getTitle();
        String category = request.getCategory() != null ? request.getCategory() : "GENERAL";
        String priority = request.getPriority() != null ? request.getPriority() : "MEDIUM";
        Long userId = request.getUserId();
        repository.save(title, category, priority, userId);
    }
}
