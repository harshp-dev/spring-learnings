package com.example.todo.controller;

import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/todos")
public class TodoController {
    private final TodoRepository todoRepository;
    public TodoController(TodoRepository todoRepository){
        this.todoRepository = todoRepository;
    }

    @PostMapping
    public Todo createTodo(@RequestBody Todo todo){
        return todoRepository.save(todo);
    }

    @GetMapping
    public List<Todo> getAllTodos(){
        return todoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Todo getTodoById(@PathVariable Long id){
        return todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found with id " + id));
    }

    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable Long id, @RequestBody Todo updatedTodo){
        Todo existingTodo = todoRepository.findById(id).orElseThrow(()-> new RuntimeException("Todo not found with this id" + id));
        existingTodo.setTitle(updatedTodo.getTitle());
        existingTodo.setDescription(updatedTodo.getDescription());
        existingTodo.setCompleted(updatedTodo.isCompleted());

        return todoRepository.save(existingTodo);
    }


    @DeleteMapping("/{id}")
    public String deleteTodoById(@PathVariable Long id){
        todoRepository.deleteById(id);
        return "Todo Deleted Successfully";
    }

}
