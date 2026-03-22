package org.homework._9_mork_sathim_pvh_spring_homework002.services.impl;

import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Student;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.StudentRequest;
import org.homework._9_mork_sathim_pvh_spring_homework002.repositories.StudentCourseReository;
import org.homework._9_mork_sathim_pvh_spring_homework002.repositories.StudentRepository;
import org.homework._9_mork_sathim_pvh_spring_homework002.services.StudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudendImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentCourseReository studentCourseReository;

    public StudendImpl(StudentRepository studentRepository, StudentCourseReository studentCourseReository) {
        this.studentRepository = studentRepository;
        this.studentCourseReository = studentCourseReository;
    }

    @Override
    public List<Student> getAllStudents(Integer page, Integer size) {
        Integer offset = size * (page -1);
        return studentRepository.getAllStudents(offset, size);
    }

    @Override
    public Student getStudentById(Long studentId) {
        return studentRepository.getStudentById(studentId);
    }

    @Override
    public Student saveStudent(StudentRequest request) {
        Student student = studentRepository.saveStudent(request);
        for (Long id: request.getCourses()){
            studentCourseReository.insertStudentCourse(student.getStudentId(),id);
        }
        return studentRepository.getStudentById(student.getStudentId());

    }

    @Override
    public Student updateStudentById(Long studentId, StudentRequest request) {
//        System.out.println(request);
        return studentRepository.updateStudentById(studentId, request);
    }

    @Override
    public Student deleteStudentById(Long studentId) {
        return studentRepository.deleteStudentById(studentId);
    }


}
