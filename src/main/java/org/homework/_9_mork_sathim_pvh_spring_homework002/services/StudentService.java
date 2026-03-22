package org.homework._9_mork_sathim_pvh_spring_homework002.services;

import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Student;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.StudentRequest;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudents(Integer page, Integer size);

    Student getStudentById(Long studentId);

    Student saveStudent(StudentRequest request);

    Student updateStudentById(Long studentId, StudentRequest request);

    Student deleteStudentById(Long studentId);
}
