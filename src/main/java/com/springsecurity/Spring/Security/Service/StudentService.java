package com.springsecurity.Spring.Security.Service;

import com.springsecurity.Spring.Security.Model.Student;
import com.springsecurity.Spring.Security.Repository.StudentRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    StudentRespository studentRespository;
    public Student save(Student student){
        return studentRespository.save(student);
    }
    public Student getStudent(String id){
        return studentRespository.findById(id).get();
    }
    public List<Student> getAllStudent(){
        return studentRespository.findAll();
    }
}
