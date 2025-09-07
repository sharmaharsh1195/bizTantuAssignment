package com.bizTantuAssignment.bizTantuAssignment.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubjectRequestDTO {
    @NotBlank(message = "Subject name is required")
    private String subjectName;
    @NotBlank(message = "Subject name is required")
    private String subjectCode;
    
    private String description;
}
