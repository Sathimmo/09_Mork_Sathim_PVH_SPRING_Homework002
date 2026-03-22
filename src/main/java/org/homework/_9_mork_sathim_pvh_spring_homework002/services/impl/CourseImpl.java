package org.homework._9_mork_sathim_pvh_spring_homework002.services.impl;

import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Course;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.CourseRequest;
import org.homework._9_mork_sathim_pvh_spring_homework002.repositories.CourseRepository;
import org.homework._9_mork_sathim_pvh_spring_homework002.services.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CourseImpl implements CourseService {
    private final CourseRepository courseRepository;

    public CourseImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<Course> getAllCourses(Integer page, Integer size) {
        Integer offset = size * (page - 1);
        return courseRepository.getAllCourses(offset,size);
    }

    @Override
    public Course getCourseById(Long courseId) {
        return courseRepository.getCourseById(courseId);
    }

    @Override
    public Course updateCourseById(Long courseId, CourseRequest request) {
        return courseRepository.updateCourseById(courseId,request);
    }

    @Override
    public Course addNewCourse(CourseRequest request) {
//        System.out.println(request);
        return courseRepository.addNewCourse(request);
    }

    @Override
    public Course deleteCourseById(Long courseId) {
        return courseRepository.deleteCourseById(courseId);
    }


}
