package com.example.Student.service;
import com.example.Student.dto.StudentRequestDTO;
import com.example.Student.dto.StudentResponseDTO;
import com.example.Student.model.Student;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class StudentService {

private Map<Integer, Student> db= new HashMap<>();
private int nextid=1;
public StudentResponseDTO addStudent(StudentRequestDTO dto){
    Student student = new Student(dto.getName(), dto.getAge(), nextid++);
    db.put(student.getId(), student);
    return new StudentResponseDTO(student.getName(),student.getAge(),student.getId());
}

public StudentResponseDTO getStudentbyId(int id){
    Student student=db.get(id);
    if(student== null) return null;
    return new StudentResponseDTO(student.getName(),student.getAge(),student.getId());

}
    public List<StudentResponseDTO> getAllStudent() {
        List<StudentResponseDTO> list = new ArrayList<>();
        for(Student st : db.values()){
            list.add(new StudentResponseDTO(st.getName(), st.getAge(),st.getId()));
        }
        return list;
    }
    public StudentResponseDTO updateStudents(int id, StudentRequestDTO dto){
 Student student=db.get(id);
 if(student==null) return null;
 student.setName(dto.getName());
 student.setAge(dto.getAge());
        return new StudentResponseDTO(student.getName(),student.getAge(),student.getId());

    }


};
//As object is created in controller and passed to Service and that object is already populated or contains data now my task is to get that data from object StudentRequestDTo and set it to Student object and store it some where