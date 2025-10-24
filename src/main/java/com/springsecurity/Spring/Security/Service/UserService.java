package com.springsecurity.Spring.Security.Service;

import com.springsecurity.Spring.Security.DTO.UserDTO;
import com.springsecurity.Spring.Security.Model.Users;
import com.springsecurity.Spring.Security.Repository.UserDTORepository;
import com.springsecurity.Spring.Security.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private  final UserRepository userRepository;
   private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, UserDTORepository userDTORepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Users save(Users user){
       user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }
    public UserDTO getUser(String id){
        Users user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(user);
    }
    public List<UserDTO> getAllUser(){
        List<Users> users = userRepository.findAll();
        return users.stream().map(this::mapToDTO).toList();
    }
    private UserDTO mapToDTO(Users user){
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        userDTO.setRole(user.getRole());
        return userDTO;
    }
}
