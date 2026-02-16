package com.example.todoapp.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.todoapp.Model.UserModel;
import java.util.Optional;

public interface UserRepository extends MongoRepository<UserModel, String> {

    Optional<UserModel> findByUsername(String username);
}
