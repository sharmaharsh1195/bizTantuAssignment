package com.bizTantuAssignment.bizTantuAssignment.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentWithSubjectsResponseDTO {
    
    private Long studentId;
    
    private String firstName;
    
    private String lastName;
    
    private String email;
    
    private String phoneNumber;
    
    private List<SubjectResponseDTO> subjects;
}
