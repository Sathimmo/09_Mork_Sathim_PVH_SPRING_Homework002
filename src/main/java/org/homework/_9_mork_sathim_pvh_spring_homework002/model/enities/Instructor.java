package org.homework._9_mork_sathim_pvh_spring_homework002.model.enities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Instructor {
    private Long instructorId;
    private String instructorName;
    private String email;
}
