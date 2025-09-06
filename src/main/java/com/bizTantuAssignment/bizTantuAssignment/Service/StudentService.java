package com.bizTantuAssignment.bizTantuAssignment.Service;

import com.bizTantuAssignment.bizTantuAssignment.Entity.Student;
import com.bizTantuAssignment.bizTantuAssignment.Entity.Subject;
import com.bizTantuAssignment.bizTantuAssignment.Repository.StudentRepository;
import com.bizTantuAssignment.bizTantuAssignment.Repository.SubjectRepository;
import com.bizTantuAssignment.bizTantuAssignment.exception.ResourceAlreadyExistsException;
import com.bizTantuAssignment.bizTantuAssignment.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    private final SubjectRepository subjectRepository;

    public StudentService(StudentRepository studentRepository, SubjectRepository subjectRepository) {
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }
    public Student addStudent(Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new ResourceAlreadyExistsException("Student with email '" + student.getEmail() + "' already exists.");
        }
        return studentRepository.save(student);
    }


    public Student updateStudent(Long studentId, Student studentDetails) {

        Student studentToUpdate = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        if (studentDetails.getEmail() != null) {
            if (!studentDetails.getEmail().equals(studentToUpdate.getEmail()) &&
                    studentRepository.existsByEmail(studentDetails.getEmail())) {
                throw new ResourceAlreadyExistsException("Student with email '" + studentDetails.getEmail() + "' already exists.");
            }
            studentToUpdate.setEmail(studentDetails.getEmail());
        }

        if (studentDetails.getFirstName() != null) {
            studentToUpdate.setFirstName(studentDetails.getFirstName());
        }
        if (studentDetails.getLastName() != null) {
            studentToUpdate.setLastName(studentDetails.getLastName());
        }
        if (studentDetails.getPhoneNumber() != null) {
            studentToUpdate.setPhoneNumber(studentDetails.getPhoneNumber());
        }
        return studentRepository.save(studentToUpdate);
    }

    public Student assignSubjectToStudent(Long studentId, Long subjectId) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        Optional<Subject> subjectOpt = subjectRepository.findById(subjectId);

        if (studentOpt.isEmpty()) {
            throw new ResourceNotFoundException("Student with ID " + studentId + " not found");
        }

        if (subjectOpt.isEmpty()) {
            throw new ResourceNotFoundException("Subject with ID " + subjectId + " not found");
        }


        Student student = studentOpt.get();
        Subject subject = subjectOpt.get();

        if (student.getSubjects().contains(subject)) {
            throw new ResourceAlreadyExistsException("Student with id " + studentId + " is already assigned subject with id " + subjectId);
        }
        student.getSubjects().add(subject);
        return studentRepository.save(student);
    }



    public List<Student> getAllStudentsWithSubjects() {
        return studentRepository.findAllStudentsWithSubjects();
    }



    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    public Optional<Student> getStudentById(Long studentId) {
        return studentRepository.findById(studentId);
    }
    
}
