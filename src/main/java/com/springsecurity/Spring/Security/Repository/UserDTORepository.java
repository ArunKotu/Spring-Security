package com.springsecurity.Spring.Security.Repository;

import com.springsecurity.Spring.Security.DTO.UserDTO;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDTORepository extends MongoRepository<UserDTO,String> {
}
