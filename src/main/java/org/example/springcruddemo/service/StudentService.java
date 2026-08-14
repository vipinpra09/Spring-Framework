package org.example.springcruddemo.service;

import org.example.springcruddemo.dto.StuReqDto;
import org.example.springcruddemo.entity.Student;
import org.example.springcruddemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {
private StudentRepository studentRepository;
public StudentService(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
}
  // with Data Transfer Object
public Student createStudent(StuReqDto studentReq) {
    Student studentRes = new   Student();
    studentRes.setName(studentReq.getName());
    studentRes.setAge(studentReq.getAge());
    return studentRepository.save(studentRes);
}

public Student getStudent(int id){
    Optional<Student> studentRes = studentRepository.findById(id);
    if(studentRes.isPresent()){
        return studentRes.get();
    }
    return null;
}
public boolean deleteStudent(int id){
    boolean isStudent = studentRepository.existsById(id);
    if(!isStudent){
        return false;
    }
    studentRepository.deleteById(id);
    return true;
}
public Student updateStudent(Student studentReq){
    Optional<Student> studentRes = studentRepository.findById(studentReq.getId());
    if(studentRes.isEmpty()){
        return null;

    }
    Student toSave = studentRes.get();
    toSave.setName(studentReq.getName());
    toSave.setAge(studentReq.getAge());
    return studentRepository.save(toSave);
}

}
