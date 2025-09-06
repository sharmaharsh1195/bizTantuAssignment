package Test;

import com.bizTantuAssignment.bizTantuAssignment.Entity.Student;
import com.bizTantuAssignment.bizTantuAssignment.Entity.Subject;
import com.bizTantuAssignment.bizTantuAssignment.Repository.StudentRepository;
import com.bizTantuAssignment.bizTantuAssignment.Repository.SubjectRepository;
import com.bizTantuAssignment.bizTantuAssignment.Service.StudentService;
import com.bizTantuAssignment.bizTantuAssignment.exception.ResourceAlreadyExistsException;
import com.bizTantuAssignment.bizTantuAssignment.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private SubjectRepository subjectRepository;

    @InjectMocks
    private StudentService studentService;

    private Student student;
    private Subject subject;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setStudentId(1L);
        student.setFirstName("harsh");
        student.setLastName("sharma");
        student.setEmail("harsh.sharma@example.com");
        student.setSubjects(new HashSet<>());

        subject = new Subject();
        subject.setSubjectId(1L);
        subject.setSubjectName("Mathematics");
        subject.setSubjectCode("MATH101");
    }

    @Test
    void testAddStudentSuccessfully() {
        when(studentRepository.existsByEmail(anyString())).thenReturn(false);
        when(studentRepository.save(any(Student.class))).thenReturn(student);
        Student savedStudent = studentService.addStudent(student);
        assertNotNull(savedStudent);
        assertEquals("harsh.sharma@example.com", savedStudent.getEmail());
        verify(studentRepository).existsByEmail("harsh.sharma@example.com");
        verify(studentRepository).save(student);
    }

    @Test
    void failAddStudentWithExistingEmail() {
        when(studentRepository.existsByEmail("harsh.sharma@example.com")).thenReturn(true);
        ResourceAlreadyExistsException exception = assertThrows(ResourceAlreadyExistsException.class, () -> {
            studentService.addStudent(student);
        });

        assertEquals("Student with email 'harsh.sharma@example.com' already exists.", exception.getMessage());
        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void updateStudentSuccessfully() {
        Student studentDetails = new Student();
        studentDetails.setFirstName("harshs");
        studentDetails.setLastName("Sharma");
        studentDetails.setEmail("harshs.sharma@example.com");

        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(studentRepository.existsByEmail("harshs.sharma@example.com")).thenReturn(false);
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Student result = studentService.updateStudent(1L, studentDetails);

        assertEquals("harshs", result.getFirstName());
        assertEquals("harshs.sharma@example.com", result.getEmail());
        verify(studentRepository).save(student);
    }

    @Test
    void failUpdateStudentWithInvalidId() {
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            studentService.updateStudent(999L, new Student());
        });

        assertEquals("Student not found with id: 999", exception.getMessage());
    }

    @Test
    void failUpdateStudentWithExistingEmail() {
        Student studentDetails = new Student();
        studentDetails.setEmail("existing@example.com");

        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(studentRepository.existsByEmail("existing@example.com")).thenReturn(true);

        ResourceAlreadyExistsException exception = assertThrows(ResourceAlreadyExistsException.class, () -> {
            studentService.updateStudent(1L, studentDetails);
        });

        assertEquals("Student with email 'existing@example.com' already exists.", exception.getMessage());
        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void assignSubjectToStudentSuccessfully() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(subjectRepository.findById(1L)).thenReturn(Optional.of(subject));
        when(studentRepository.save(any(Student.class))).thenReturn(student);

        Student result = studentService.assignSubjectToStudent(1L, 1L);

        assertTrue(result.getSubjects().contains(subject));
        verify(studentRepository).save(student);
    }

    @Test
    void failAssignSubjectToStudentWithInvalidStudentId() {
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            studentService.assignSubjectToStudent(999L, 1L);
        });
    }

    @Test
    void subjectNotFoundSubjectAssignFail() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(subjectRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            studentService.assignSubjectToStudent(1L, 999L);
        });
    }

    @Test
    void alreadyAssignedSubjectAssignFail() {
        student.getSubjects().add(subject);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(subjectRepository.findById(1L)).thenReturn(Optional.of(subject));

        ResourceAlreadyExistsException exception = assertThrows(ResourceAlreadyExistsException.class, () -> {
            studentService.assignSubjectToStudent(1L, 1L);
        });

        assertEquals("Student with id 1 is already assigned subject with id 1", exception.getMessage());
        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void getAllStudentsWithSubjectsSuccessfully() {
        student.getSubjects().add(subject);
        List<Student> studentList = Collections.singletonList(student);
        when(studentRepository.findAllStudentsWithSubjects()).thenReturn(studentList);

        List<Student> result = studentService.getAllStudentsWithSubjects();

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        assertTrue(result.get(0).getSubjects().contains(subject));
        verify(studentRepository).findAllStudentsWithSubjects();
    }
}
