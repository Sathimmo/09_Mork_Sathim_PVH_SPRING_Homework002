package org.homework._9_mork_sathim_pvh_spring_homework002.services.impl;

import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Instructor;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.requests.InstructorRequest;
import org.homework._9_mork_sathim_pvh_spring_homework002.repositories.InstructorRepository;
import org.homework._9_mork_sathim_pvh_spring_homework002.services.InstructorService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class InstructorImpl implements InstructorService {
    private final InstructorRepository instructorRepository;

    public InstructorImpl(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<Instructor> getAllInstructor(Integer page, Integer size) {
        Integer offset = size * (page -1);
        return instructorRepository.getAllInstructor(offset,size);
    }

    @Override
    public Instructor addNewInstructor(InstructorRequest request) {
        return instructorRepository.addNewInstructor(request);
    }

    @Override
    public Instructor getInstructorById(Long instructorId) {
        return instructorRepository.getInstructorById(instructorId);
    }

    @Override
    public Instructor updateInstructorById(Long instructorId, InstructorRequest request) {
        return instructorRepository.updateInstructorById(instructorId,request);
    }

    @Override
    public Instructor deleteInstructorById(Long instructorId) {
        return instructorRepository.deleteInstructorById(instructorId);
    }

}
