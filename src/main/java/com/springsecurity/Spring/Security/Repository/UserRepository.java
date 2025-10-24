package com.springsecurity.Spring.Security.Repository;

import com.springsecurity.Spring.Security.Model.Users;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<Users,String> {
    public Users findByUsername(String username);
}
