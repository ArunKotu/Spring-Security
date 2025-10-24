package com.springsecurity.Spring.Security.Controller;

import com.springsecurity.Spring.Security.DTO.UserDTO;
import com.springsecurity.Spring.Security.Model.Users;
import com.springsecurity.Spring.Security.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    UserService userService;
    @GetMapping
    public List<UserDTO> getAllUser(){
        return userService.getAllUser();
    }
    @GetMapping("/{id}")
    public UserDTO getUser(@PathVariable String id){
        return userService.getUser(id);
    }
    @PostMapping
    public Users saveUser(@RequestBody Users user){
        return userService.save(user);
    }
}
