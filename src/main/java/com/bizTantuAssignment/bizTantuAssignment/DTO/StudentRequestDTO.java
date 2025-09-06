package com.bizTantuAssignment.bizTantuAssignment.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequestDTO {
    
    private String firstName;
    
    private String lastName;
    
    private String email;
    
    private String phoneNumber;
}
