package org.homework._9_mork_sathim_pvh_spring_homework002.repositories;

import org.apache.ibatis.annotations.*;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Course;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.CourseRequest;

import java.util.List;

@Mapper
public interface CourseRepository {
    @Results(id = "courseMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "instructor", column = "instructor_id",
            one = @One(select = "org.homework._9_mork_sathim_pvh_spring_homework002.repositories.InstructorRepository.getInstructorById")),
//            @Result(property = "students", column = "student_id", many = @Many(select = "org.homework._9_mork_sathim_pvh_spring_homework002.repositories.StudentCourseReository.getCoursesByStudentId"))

    })
    @Select("""
        SELECT * FROM courses OFFSET #{offset} LIMIT #{size}
    """)
    List<Course> getAllCourses(Integer offset, Integer size);

    @ResultMap("courseMapper")
    @Select("""
        SELECT * FROM courses WHERE course_id = #{courseId};
    """)
    Course getCourseById(Long courseId);

    @ResultMap("courseMapper")
    @Select("""
        UPDATE courses
        SET course_name = #{req.courseName}, 
            description = #{req.description},
            instructor_id = #{req.instructorId}
        WHERE course_id = #{courseId}
        RETURNING *
    """)
    Course updateCourseById(Long courseId, @Param("req") CourseRequest request);

    @ResultMap("courseMapper")
    @Select("""
        INSERT INTO courses (course_name, description, instructor_id)
        VALUES (#{req.courseName}, #{req.description}, #{req.instructorId})
        RETURNING *
    """)
    Course addNewCourse(@Param("req") CourseRequest request);

    @ResultMap("courseMapper")
    @Select("""
        DELETE FROM courses
        WHERE course_id = #{courseId}
        RETURNING *
    """)
    Course deleteCourseById(Long courseId);
}
