package com.example.todoapp.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.todoapp.Model.TodoModel;
import java.util.List;

public interface TodoRepository extends MongoRepository<TodoModel, String> {

    List<TodoModel> findByUserId(String userId);
    List<TodoModel> findByCompleted(boolean completed);
}
