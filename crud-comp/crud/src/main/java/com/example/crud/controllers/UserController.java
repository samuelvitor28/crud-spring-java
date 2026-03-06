package com.example.crud.controllers;

import com.example.crud.domain.RequestUser;
import com.example.crud.domain.User;
import jakarta.validation.Valid;
import com.example.crud.domain.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;



@RestController
@RequestMapping("/user")
public class UserController{
    @Autowired
    private UserRepository repository;

    @GetMapping
    public ResponseEntity getAllUsers(){
        var allUsers = repository.findAll();
        return ResponseEntity.ok(allUsers);
    }

    @PostMapping
    public ResponseEntity registerUser(@RequestBody @Valid RequestUser data){
        User newUser = new User(data);
        repository.save(newUser);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    @Transactional
    public ResponseEntity<User> updateUser(@RequestBody @Valid RequestUser data){
        Optional<User> optionalUser = repository.findById(data.id());
        if(optionalUser.isPresent()){
            User user = optionalUser.get();
            user.setName(data.name());
            user.setEmail(data.email());
            user.setPassword(data.password());
            return ResponseEntity.ok(user);
        }
        else {
            throw new EntityNotFoundException("Usuário não encontrado");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
