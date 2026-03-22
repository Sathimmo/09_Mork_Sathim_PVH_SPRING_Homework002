package org.homework._9_mork_sathim_pvh_spring_homework002.repositories;

import org.apache.ibatis.annotations.*;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Student;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.StudentRequest;

import java.util.List;

@Mapper
public interface StudentRepository {

    @Results(id = "studentMapper", value = {
            @Result(property = "studentId", column = "student_id"),
            @Result(property = "studentName", column = "student_name"),
            @Result(property = "phoneNumber", column = "phone_number"),
            @Result(property = "courses", column = "student_id",
                    many = @Many(select = "org.homework._9_mork_sathim_pvh_spring_homework002.repositories.StudentCourseReository.getCoursesByStudentId"))
    })
    @Select("""
        SELECT * FROM students OFFSET #{offset} LIMIT #{size}
    """)
    List<Student> getAllStudents(Integer offset, Integer size);

    @ResultMap("studentMapper")
    @Select("""
        SELECT * FROM students WHERE student_id = #{studentId}
    """)
    Student getStudentById(Long studentId);

    @ResultMap("studentMapper")
    @Select("""
        INSERT INTO students (student_name, email, phone_number)
        VALUES (#{req.studentName}, #{req.email}, #{req.phoneNumber})
        RETURNING *
    """)
    Student saveStudent(@Param("req") StudentRequest request);

    @ResultMap("studentMapper")
    @Select("""
        UPDATE students
        SET student_name = #{req.studentName}, 
            email = #{req.email}, 
            phone_number = #{req.phoneNumber}
        WHERE student_id = #{studentId}
        RETURNING *
    """)
    Student updateStudentById(Long studentId, @Param("req") StudentRequest request);

    @ResultMap("studentMapper")
    @Select("""
        DELETE FROM students
        WHERE student_id = #{studentId}
        RETURNING *
    """)
    Student deleteStudentById(Long studentId);

}
