package org.homework._9_mork_sathim_pvh_spring_homework002.services;

import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Instructor;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.InstructorRequest;

import java.util.List;

public interface InstructorService {
    List<Instructor> getAllInstructor(Integer page, Integer size);

    Instructor addNewInstructor(InstructorRequest request);

    Instructor getInstructorById(Long instructorId);

    Instructor updateInstructorById(Long instructorId, InstructorRequest request);

    Instructor deleteInstructorById(Long instructorId);
}
