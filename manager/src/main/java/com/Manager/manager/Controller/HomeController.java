package com.Manager.manager.Controller;


import com.Manager.manager.Entity.UserData;
import com.Manager.manager.Repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class HomeController {

    List<String> fileNames;

    @Autowired
    private UserRepository repository;
    @Autowired
    private PasswordEncoder passwordEncoder;


//    @GetMapping("/")
//    public String home(){
//        return "home";
//    }

    @GetMapping("/login")
    public String showLoginPage(){
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("userData", new UserData());
        return "register";
    }

    @PostMapping("/register")
    public String  addUser(@ModelAttribute UserData user){

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        repository.save(user);
        return "redirect:/login";
    }


    @GetMapping("/")
    public String app(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        String uploadDir = System.getProperty("user.dir") + "/ImageFolder/" + username + "/";
        File folder = new File(uploadDir);

        fileNames = new ArrayList<>();

        if (folder.exists() && folder.isDirectory()) {
            for (File file : folder.listFiles()) {
                fileNames.add("/ImageFolder/" + username + "/" + file.getName());

            }
        }


//        System.out.println(fileNames);
//        System.out.println(fileNames);
        model.addAttribute("list", fileNames);
//        model.addAttribute("pic","Screenshot 2024-09-27 100640.png" );

        return "welcome";
    }

    @PostMapping("/upload")
    public String fileUpload(@RequestParam("photo") MultipartFile photo) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        try {

            Path uploadDir = Paths.get(System.getProperty("user.dir"), "ImageFolder", username);
            File directory = uploadDir.toFile();

            if (!directory.exists()) {
                directory.mkdirs();
            }


            String originalFilename = Paths.get(photo.getOriginalFilename()).getFileName().toString();
            Path filePath = uploadDir.resolve(originalFilename);


            photo.transferTo(filePath.toFile());

        } catch (IOException e) {
            e.printStackTrace();
        }

        return "redirect:/";
    }


    @PostMapping("/deletePic")
    public String deletePic(@RequestParam String filename){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        String fullPath = System.getProperty("user.dir") + filename;
        File fileToDelete = new File(fullPath);

        if (fileToDelete.exists()) {
            fileToDelete.delete();

        }
        return "redirect:/";

    }




}
