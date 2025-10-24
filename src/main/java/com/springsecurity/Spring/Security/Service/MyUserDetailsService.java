package com.springsecurity.Spring.Security.Service;

import com.springsecurity.Spring.Security.Model.Users;
import com.springsecurity.Spring.Security.Repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {
   private final UserRepository userRepository;

    public MyUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users = userRepository.findByUsername(username);
        if(users==null){
            throw new UsernameNotFoundException("User Not found");
        }
        return org.springframework.security.core.userdetails.User.withUsername(users.getUsername()).password(users.getPassword())
                .roles(users.getRole()).build();
    }
}
