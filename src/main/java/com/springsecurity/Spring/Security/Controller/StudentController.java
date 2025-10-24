package com.springsecurity.Spring.Security.Controller;

import com.springsecurity.Spring.Security.Model.Student;
import com.springsecurity.Spring.Security.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    @Autowired
    StudentService studentService;
    @GetMapping
    public List<Student> getAllStudent(){
        return studentService.getAllStudent();
    }
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id){
        return studentService.getStudent(id);
    }
    @PostMapping
    public Student saveStudent(@RequestBody Student student){
        return studentService.save(student);
    }
}
