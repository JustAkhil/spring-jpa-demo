package com.example.jpademo;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping
    private UserClassSpringBoot createUser(@RequestBody UserClassSpringBoot user){
        return userService.createUser(user);
    }
    @GetMapping
    private List<UserClassSpringBoot> getUsers(){
        return userService.getUsers();
    }
}
