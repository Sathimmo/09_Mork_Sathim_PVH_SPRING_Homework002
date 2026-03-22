package org.homework._9_mork_sathim_pvh_spring_homework002.services;

import org.apache.ibatis.annotations.Mapper;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Course;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.CourseRequest;

import java.util.List;

public interface CourseService {
    List<Course> getAllCourses(Integer page, Integer size);

    Course getCourseById(Long courseId);

    Course updateCourseById(Long courseId, CourseRequest request);

    Course addNewCourse(CourseRequest request);

    Course deleteCourseById(Long courseId);
}
