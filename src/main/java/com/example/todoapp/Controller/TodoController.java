package com.example.todoapp.Controller;

import com.example.todoapp.Model.TodoModel;
import com.example.todoapp.Service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
class TodoController {

    private final TodoService todoService;

    @GetMapping
    public List<TodoModel> getAll() {
        return todoService.getAllTodos();
    }
    @PutMapping("/{id}")
    public TodoModel updateTodo(@PathVariable String id,
                                @RequestBody TodoModel updatedTodo) {
        return todoService.updateTodo(id, updatedTodo);
    }


    @PostMapping
    public TodoModel create(@RequestBody TodoModel todo) {
        return todoService.saveTodo(todo);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        todoService.deleteTodo(id);
    }
}
