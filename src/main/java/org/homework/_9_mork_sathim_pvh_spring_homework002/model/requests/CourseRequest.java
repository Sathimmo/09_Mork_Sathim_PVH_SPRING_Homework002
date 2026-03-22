package org.homework._9_mork_sathim_pvh_spring_homework002.model.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.homework._9_mork_sathim_pvh_spring_homework002.model.enities.Instructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseRequest {
    private String courseName;
    private String description;
    private Long instructorId;
}
