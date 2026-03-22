package org.homework._9_mork_sathim_pvh_spring_homework002.repositories;

import org.apache.ibatis.annotations.*;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Instructor;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.InstructorRequest;

import java.util.List;

@Mapper
public interface InstructorRepository {
    @Results(id = "instructorMapper", value = {
            @Result(property = "instructorId", column = "instructor_id"),
            @Result(property = "instructorName", column = "instructor_name"),
    })
    @Select("""
        SELECT * FROM instructors OFFSET #{offset} LIMIT #{size}
    """)
    List<Instructor> getAllInstructor(Integer offset, Integer size);

    @ResultMap("instructorMapper")
    @Select("""
        INSERT INTO instructors (instructor_name, email)
        VALUES (#{req.instructorName}, #{req.email})
        RETURNING *
    """)
    Instructor addNewInstructor(@Param("req") InstructorRequest request);

    @ResultMap("instructorMapper")
    @Select("""
        SELECT * FROM instructors WHERE instructor_id = #{instructorId}
    """)
    Instructor getInstructorById(Long instructorId);

    @ResultMap("instructorMapper")
    @Select("""
        UPDATE instructors
        SET instructor_name = #{req.instructorName}, 
            email = #{req.email}
        WHERE instructor_id = #{instructorId}
        RETURNING *
    """)
    Instructor updateInstructorById(Long instructorId, @Param("req") InstructorRequest request);

    @ResultMap("instructorMapper")
    @Select("""
        DELETE FROM instructors
        WHERE instructor_id = #{instructorId}
        RETURNING *
    """)
    Instructor deleteInstructorById(Long instructorId);
}
