package org.homework._9_mork_sathim_pvh_spring_homework002.controllers;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Course;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Instructor;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.CourseRequest;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.response.ApiResponse;
import org.homework._9_mork_sathim_pvh_spring_homework002.services.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    @Operation(summary = "Get all courses")
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size){
        List<Course> courses = courseService.getAllCourses(page,size);

        ApiResponse<List<Course>> response = ApiResponse.<List<Course>>builder().success(true).status(HttpStatus.OK).message("Fetched course successfully").payload(courses).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{course-id})")
    @Operation(summary = "Get course by Id")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable("course-id") Long courseId){
        Course course = courseService.getCourseById(courseId);

        ApiResponse<Course> response = ApiResponse.<Course>builder().success(true).status(HttpStatus.OK).message("Fetched course successfully").payload(course).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{course-id}")
    @Operation(summary = "Update course by id")
    public ResponseEntity<ApiResponse<Course>> updateCourseById(@PathVariable("course-id") Long courseId, @RequestBody CourseRequest request){
        Course course = courseService.updateCourseById(courseId,request);

        ApiResponse<Course> response = ApiResponse.<Course>builder().success(true).status(HttpStatus.OK).message("Course found successfully").payload(course).timestamp(Instant.now()).build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    @Operation(summary = "Create a new course")
    public ResponseEntity<ApiResponse<Course>> addNewCourse(@RequestBody CourseRequest request){
        Course course = courseService.addNewCourse(request);

        ApiResponse<Course> response = ApiResponse.<Course>builder().success(true).status(HttpStatus.CREATED).message("Course created successfully").payload(course).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{course-id}")
    @Operation(summary = "Delete course by Id")
    public ResponseEntity<ApiResponse<Course>> deleteCourseById(@PathVariable("course-id") Long courseId){
        Course course = courseService.deleteCourseById(courseId);

        ApiResponse<Course> response = ApiResponse.<Course>builder().success(true).status(HttpStatus.CREATED).message("Course delet successfully").payload(course).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
