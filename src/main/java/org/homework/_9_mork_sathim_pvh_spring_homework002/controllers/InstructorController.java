package org.homework._9_mork_sathim_pvh_spring_homework002.controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Instructor;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.InstructorRequest;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.response.ApiResponse;
import org.homework._9_mork_sathim_pvh_spring_homework002.services.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/instructors")
public class InstructorController {
    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping()
    @Operation(summary = "Get all instructor")
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor(@RequestParam(defaultValue =  "1") Integer page, @RequestParam(defaultValue = "10") Integer size){
       List<Instructor> instructors = instructorService.getAllInstructor(page,size);

        if (instructors.isEmpty()) {
            ApiResponse<List<Instructor>> response = ApiResponse.<List<Instructor>>builder().success(false).status(HttpStatus.NOT_FOUND).message("No instructors found").payload(null).timestamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

       ApiResponse<List<Instructor>> response = ApiResponse.<List<Instructor>>builder().success(true).status(HttpStatus.OK).message("Fetched instructor successfully").payload(instructors).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping()
    @Operation(summary = "Create a new instructor")
    public ResponseEntity<ApiResponse<Instructor>> addNewInstructor(@RequestBody InstructorRequest request){
        Instructor instructor = instructorService.addNewInstructor(request);

        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(true).status(HttpStatus.CREATED).message("Instructor created successfully").payload(instructor).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{instructor-id}")
    @Operation(summary = "Get instructor by Id")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable("instructor-id") Long instructorId){
        Instructor instructor = instructorService.getInstructorById(instructorId);

        if (instructor == null) {
            ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(false).status(HttpStatus.NOT_FOUND).message("No instructors found with given ID").payload(null).timestamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(true).status(HttpStatus.OK).message("Fetched instructor successfully").payload(instructor).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.FOUND).body(response);
    }

    @PutMapping("/{instructor-id}")
    @Operation(summary = "Update instructor by Id")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructorById(@PathVariable("instructor-id") Long instructorId, @RequestBody InstructorRequest request){
        Instructor instructor = instructorService.updateInstructorById( instructorId, request);

        if (instructor == null) {
            ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(false).status(HttpStatus.NOT_FOUND).message("No instructors found with given ID").payload(null).timestamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(true).status(HttpStatus.OK).message("Instructor found successfully").payload(instructor).timestamp(Instant.now()).build();

        return ResponseEntity.status(HttpStatus.OK).body(response);

    }
    @DeleteMapping("/{instructor-id}")
    @Operation(summary = "Delete instructor by Id")
    public Instructor deleteInstructorById(@PathVariable("instructor-id") Long instructorId){
        return instructorService.deleteInstructorById(instructorId);
    }

}
