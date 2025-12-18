package com.example.Student.controller;
import com.example.Student.dto.StudentResponseDTO;
import com.example.Student.dto.StudentRequestDTO;
import com.example.Student.model.Student;
import com.example.Student.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class StudentController {

    final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }
    @PostMapping("/students")
public StudentResponseDTO addStudents(@RequestBody StudentRequestDTO dto){
    return studentService.addStudent(dto);

}
@GetMapping("/{id}")
    public StudentResponseDTO getStudentbyId(@PathVariable int id){
        return studentService.getStudentbyId(id);
}
@GetMapping("/student")
public List<StudentResponseDTO> getAllStudents(){
        return studentService.getAllStudent();
}
@PutMapping("/change{id}")
    public StudentResponseDTO updateStudent(@PathVariable int id, @RequestBody StudentRequestDTO dto){
        return studentService.updateStudents(id, dto);
}
}