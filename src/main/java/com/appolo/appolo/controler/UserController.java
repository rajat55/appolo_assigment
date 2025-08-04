package com.appolo.appolo.controler;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.appolo.appolo.entity.LoginRequest;
import com.appolo.appolo.entity.User;
import com.appolo.appolo.repository.UserRepo;
import com.appolo.appolo.service.UserService;
import com.appolo.appolo.service.UserServiceImpl;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private UserServiceImpl userServiceImpl;
    

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userServiceImpl.register(user);
    }
    
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest user) {
        return userServiceImpl.login(user);
    }
    
  

    @GetMapping("/all")
    public List<User> getAll() {
        return userService.getAllUsers();
    }

    @GetMapping("/get/{id}")
    public User getById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
}
