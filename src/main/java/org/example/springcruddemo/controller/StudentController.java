package org.example.springcruddemo.controller;

import jakarta.validation.Valid;
import org.example.springcruddemo.dto.StuReqDto;
import org.example.springcruddemo.entity.Student;
import org.example.springcruddemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    // With DTO and Validation
   @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody @Valid StuReqDto stuReqDto){
        Student createdStudent = studentService.createStudent(stuReqDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
   }
   @GetMapping("/get")
   public ResponseEntity<Student> getStudent(@RequestParam int id) {
       Student studentResp = studentService.getStudent(id);

       if(studentResp == null) {
           return ResponseEntity.notFound().build();
       }
       return ResponseEntity.ok(studentResp);
   }

   @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStudent(@RequestParam int id){
        boolean isDeleted = studentService.deleteStudent(id);
        if(!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Id Deleted Successfully");
   }
   @PutMapping("/update")
    public ResponseEntity<Student> updateStudent(@RequestBody Student studentReq, @RequestParam int id){
        Student studentRes = studentService.updateStudent(studentReq);
        if(studentRes == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentRes);
   }

}
