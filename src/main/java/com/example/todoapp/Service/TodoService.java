package com.example.todoapp.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.todoapp.Repository.TodoRepository;
import com.example.todoapp.Model.TodoModel;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;

    public List<TodoModel> getAllTodos() {
        return todoRepository.findAll();
    }

    public TodoModel saveTodo(TodoModel todo) {
        return todoRepository.save(todo);
    }

    public void deleteTodo(String id) {
        todoRepository.deleteById(id);
    }

    public TodoModel updateTodo(String id, TodoModel updatedTodo) {

        TodoModel existing = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        existing.setTitle(updatedTodo.getTitle());
        existing.setCompleted(updatedTodo.isCompleted());

        return todoRepository.save(existing);
    }

}
