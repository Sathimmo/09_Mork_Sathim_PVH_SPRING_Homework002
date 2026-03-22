package org.homework._9_mork_sathim_pvh_spring_homework002.model.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Course;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentRequest {
    private String studentName;
    private String email;
    private String phoneNumber;
    private List<Long> courses;
}
