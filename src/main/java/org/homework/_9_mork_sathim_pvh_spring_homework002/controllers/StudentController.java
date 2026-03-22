package org.homework._9_mork_sathim_pvh_spring_homework002.controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Instructor;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Student;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.StudentRequest;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.response.ApiResponse;
import org.homework._9_mork_sathim_pvh_spring_homework002.services.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    @Operation(summary = "Get all students")
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents(@RequestParam(defaultValue =  "1") Integer page, @RequestParam(defaultValue = "10") Integer size){

        List<Student> students = studentService.getAllStudents(page,size);

        ApiResponse<List<Student>> response = ApiResponse.<List<Student>>builder().success(true).status(HttpStatus.OK).message("Fetched student successfully").payload(students).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{student-id}")
    @Operation(summary = "Get student by ID")
    public ResponseEntity<ApiResponse<Student>> getStudentById(@PathVariable("student-id") Long studentId){
        Student student = studentService.getStudentById(studentId);

        ApiResponse<Student> response = ApiResponse.<Student>builder().success(true).status(HttpStatus.OK).message("Fetched student successfully").payload(student).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping()
    @Operation(summary = "Create a new student")
    public ResponseEntity<ApiResponse<Student>> saveStudent(@RequestBody StudentRequest request){

        Student student = studentService.saveStudent(request);

        ApiResponse<Student> response = ApiResponse.<Student>builder().success(true).status(HttpStatus.OK).message("Create student successfully").payload(student).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PutMapping("/{student-id}")
    @Operation(summary = "Update student by Id")
    public ResponseEntity<ApiResponse<Student>> updateStudentById(@PathVariable("student-id") Long studentId, @RequestBody StudentRequest request){
        Student student = studentService.updateStudentById(studentId,request);

        ApiResponse<Student> response = ApiResponse.<Student>builder().success(true).status(HttpStatus.OK).message("Update student successfully").payload(student).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{student-id}")
    @Operation(summary = "Delete student by Id")
    public ResponseEntity<ApiResponse<Student>> deleteStudentById (@PathVariable("student-id") Long studentId){
        Student student = studentService.deleteStudentById(studentId);

        ApiResponse<Student> response = ApiResponse.<Student>builder().success(true).status(HttpStatus.OK).message("Create student successfully").payload(student).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
