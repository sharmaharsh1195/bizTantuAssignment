package com.bizTantuAssignment.bizTantuAssignment.Controller;

import com.bizTantuAssignment.bizTantuAssignment.Entity.Student;
import com.bizTantuAssignment.bizTantuAssignment.Entity.Subject;
import com.bizTantuAssignment.bizTantuAssignment.DTO.*;
import com.bizTantuAssignment.bizTantuAssignment.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/addStudent")
    public ResponseEntity<StudentResponseDTO> addStudent(@Valid @RequestBody StudentRequestDTO studentRequestDTO) {
        Student student = convertToEntity(studentRequestDTO);
        Student savedStudent = studentService.addStudent(student);
        StudentResponseDTO responseDTO = convertToResponseDTO(savedStudent);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }


    @PatchMapping("/updateStudent/{studentId}")
    public ResponseEntity<StudentResponseDTO> updateStudent(@PathVariable Long studentId, @RequestBody StudentRequestDTO studentRequestDTO) {
            Student student = convertToEntity(studentRequestDTO);
            Student updatedStudent = studentService.updateStudent(studentId, student);
            StudentResponseDTO responseDTO = convertToResponseDTO(updatedStudent);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @PostMapping("/assignSubject/{studentId}/subjects/{subjectId}")
    public ResponseEntity<StudentWithSubjectsResponseDTO> assignSubjectToStudent(@PathVariable Long studentId, @PathVariable Long subjectId) {
            Student updatedStudent = studentService.assignSubjectToStudent(studentId, subjectId);
            StudentWithSubjectsResponseDTO responseDTO = convertToWithSubjectsResponseDTO(updatedStudent);
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    @GetMapping("/getAllStudentsWithSubjects")
    public ResponseEntity<List<StudentWithSubjectsResponseDTO>> getAllStudentsWithSubjects() {
        List<Student> studentsWithSubjects = studentService.getAllStudentsWithSubjects();
        List<StudentWithSubjectsResponseDTO> responseDTOs = studentsWithSubjects.stream()
                .map(this::convertToWithSubjectsResponseDTO)
                .collect(Collectors.toList());
        return new ResponseEntity<>(responseDTOs, HttpStatus.OK);
    }

    @GetMapping("/getAllStudents")
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        List<StudentResponseDTO> responseDTOs = students.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());

        return new ResponseEntity<>(responseDTOs, HttpStatus.OK);
    }

    @GetMapping("/getStudentById/{studentId}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long studentId) {
        Optional<Student> student = studentService.getStudentById(studentId);
        if (student.isPresent()) {
            StudentResponseDTO responseDTO = convertToResponseDTO(student.get());
            return new ResponseEntity<>(responseDTO, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }


    private Student convertToEntity(StudentRequestDTO dto) {
        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setPhoneNumber(dto.getPhoneNumber());
        return student;
    }

    private StudentResponseDTO convertToResponseDTO(Student student) {
        return new StudentResponseDTO(
                student.getStudentId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPhoneNumber()
        );
    }

    private StudentWithSubjectsResponseDTO convertToWithSubjectsResponseDTO(Student student) {
        List<SubjectResponseDTO> subjectDTOs = student.getSubjects().stream()
                .map(this::convertSubjectToResponseDTO)
                .collect(Collectors.toList());

        return new StudentWithSubjectsResponseDTO(
                student.getStudentId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPhoneNumber(),
                subjectDTOs
        );
    }

    private SubjectResponseDTO convertSubjectToResponseDTO(Subject subject) {
        return new SubjectResponseDTO(
                subject.getSubjectId(),
                subject.getSubjectName(),
                subject.getSubjectCode(),
                subject.getDescription()
        );
    }
}
