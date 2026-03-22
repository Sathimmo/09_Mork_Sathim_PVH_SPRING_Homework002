package org.homework._9_mork_sathim_pvh_spring_homework002.repositories;

import org.apache.ibatis.annotations.*;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Course;

import java.util.List;
@Mapper
public interface StudentCourseReository {

//    @Results(id = "studentCourseMapper", value = {
//            @Result(property = "courseId", column = "course_id"),
//            @Result(property = "studentId", column = "student_id")
//    })
//    @Select("""
//        SELECT * FROM student_courses sc
//            INNER JOIN courses c ON sc.course_id = c.course_id
//        WHERE student_id = #{studentId};
//    """)
//    List<Course>getCoursesByStudentId(Long studentId);
@ResultMap("org.homework._9_mork_sathim_pvh_spring_homework002.repositories.CourseRepository.courseMapper")
@Select("""
        SELECT c.* FROM courses c
        INNER JOIN student_courses sc ON c.course_id = sc.course_id
        WHERE sc.student_id = #{studentId}
    """)
List<Course> getCoursesByStudentId(@Param("studentId") Long studentId);

    @ResultMap("org.homework._9_mork_sathim_pvh_spring_homework002.repositories.CourseRepository.courseMapper")
    @Insert("""
        INSERT INTO student_courses (student_id, course_id)
        VALUES (#{studentId}, #{courseId})
    """)
    void insertStudentCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);

    @ResultMap("org.homework._9_mork_sathim_pvh_spring_homework002.repositories.CourseRepository.courseMapper")
    @Update("""
        INSERT INTO student_courses (student_id, course_id)
        VALUES (#{studentId}, #{courseId})
    """)
    void updateStudentCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);
}
