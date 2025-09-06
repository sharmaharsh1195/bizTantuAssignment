package com.bizTantuAssignment.bizTantuAssignment.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubjectResponseDTO {
    
    private Long subjectId;
    
    private String subjectName;
    
    private String subjectCode;
    
    private String description;
}
