package com.example.todoapp.Model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "todos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoModel {

    @Id
    private String id;

    private String title;
    private boolean completed;
    private String userId;   // optional if todos belong to users
}
