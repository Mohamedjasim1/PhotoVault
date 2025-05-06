package com.Manager.manager.Controller;


import com.Manager.manager.Entity.UserData;
import com.Manager.manager.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserRepository repository;
    @Autowired
    private PasswordEncoder passwordEncoder;







//    @GetMapping("/display")
//    public List<UserData> viewUser(){
//        return repository.findAll();
//    }
//
//    @GetMapping("/display/{name}")
//    public UserData view(@PathVariable String name){
//        UserData userData=repository.findByUsername(name);
//
//        return userData;
//    }

    @DeleteMapping("/delete/{name}")
    public ResponseEntity<Void> delete(@PathVariable String name){
        UserData userData=repository.findByUsername(name);
        repository.delete(userData);

        return ResponseEntity.ok().build();
    }



}
