package com.bizTantuAssignment.bizTantuAssignment.Controller;

import com.bizTantuAssignment.bizTantuAssignment.Entity.Subject;
import com.bizTantuAssignment.bizTantuAssignment.DTO.SubjectRequestDTO;
import com.bizTantuAssignment.bizTantuAssignment.DTO.SubjectResponseDTO;
import com.bizTantuAssignment.bizTantuAssignment.Service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @PostMapping("/addSubject")
    public ResponseEntity<SubjectResponseDTO> addSubject(@Valid @RequestBody SubjectRequestDTO subjectRequestDTO) {
            Subject subject = convertToEntity(subjectRequestDTO);
            Subject savedSubject = subjectService.addSubject(subject);
            SubjectResponseDTO responseDTO = convertToResponseDTO(savedSubject);
            return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);

    }

    @DeleteMapping("/deleteSubject/{subjectId}")
    public ResponseEntity<String> deleteSubject(@PathVariable Long subjectId) {
            subjectService.deleteSubject(subjectId);
            return new ResponseEntity<>("Subject deleted successfully", HttpStatus.OK);
    }


    @GetMapping("/getAllSubjects")
    public ResponseEntity<List<SubjectResponseDTO>> getAllSubjects() {
        List<Subject> subjects = subjectService.getAllSubjects();
        List<SubjectResponseDTO> responseDTOs = subjects.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());

        return new ResponseEntity<>(responseDTOs, HttpStatus.OK);
    }

    @GetMapping("/getSubjectById/{subjectId}")
    public ResponseEntity<SubjectResponseDTO> getSubjectById(@PathVariable Long subjectId) {
        Optional<Subject> subject = subjectService.getSubjectById(subjectId);
        if (subject.isPresent()) {
            SubjectResponseDTO responseDTO = convertToResponseDTO(subject.get());
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }



    private Subject convertToEntity(SubjectRequestDTO dto) {
        Subject subject = new Subject();
        subject.setSubjectName(dto.getSubjectName());
        subject.setSubjectCode(dto.getSubjectCode());
        subject.setDescription(dto.getDescription());
        return subject;
    }

    private SubjectResponseDTO convertToResponseDTO(Subject subject) {
        return new SubjectResponseDTO(
                subject.getSubjectId(),
                subject.getSubjectName(),
                subject.getSubjectCode(),
                subject.getDescription()
        );
    }
}
