package com.springsecurity.Spring.Security.Repository;

import com.springsecurity.Spring.Security.Model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

@Repository
public interface StudentRespository extends MongoRepository<Student,String> {
}
