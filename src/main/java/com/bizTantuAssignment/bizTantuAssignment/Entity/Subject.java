package com.bizTantuAssignment.bizTantuAssignment.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "subjects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subjectId;

    @Column(nullable = false, unique = true)
    private String subjectName;

    @Column(nullable = false, unique = true)
    private String subjectCode;

    private String description;

    @ManyToMany(mappedBy = "subjects", fetch = FetchType.LAZY)
    private Set<Student> students = new HashSet<>();


    public Subject(String subjectName, String subjectCode, String description) {
        this.subjectName = subjectName;
        this.subjectCode = subjectCode;
        this.description = description;
        this.students = new HashSet<>();
    }


}