package com.bizTantuAssignment.bizTantuAssignment.Service;

import com.bizTantuAssignment.bizTantuAssignment.Entity.Subject;
import com.bizTantuAssignment.bizTantuAssignment.Repository.SubjectRepository;
import com.bizTantuAssignment.bizTantuAssignment.exception.ResourceAlreadyExistsException;
import com.bizTantuAssignment.bizTantuAssignment.exception.ResourceNotFoundException;
import com.bizTantuAssignment.bizTantuAssignment.exception.SubjectInUseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public SubjectService(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    public Subject addSubject(Subject subject) {
        if (subjectRepository.existsBySubjectCode(subject.getSubjectCode())) {
            throw new ResourceAlreadyExistsException("Subject with code " + subject.getSubjectCode() + " already exists");
        }
        if (subjectRepository.existsBySubjectName(subject.getSubjectName())) {
            throw new ResourceAlreadyExistsException("Subject with name " + subject.getSubjectName() + " already exists");
        }
        return subjectRepository.save(subject);
    }

    public void deleteSubject(Long subjectId) {
        Optional<Subject> subjectOpt = subjectRepository.findById(subjectId);
        
        if (subjectOpt.isEmpty()) {
            throw new ResourceNotFoundException("Subject with ID " + subjectId + " not found");
        }
        if (subjectRepository.hasAssignedStudents(subjectId)) {
            throw new SubjectInUseException("Cannot delete subject. It is assigned to one or more students.");
        }
        
        subjectRepository.deleteById(subjectId);
    }

    public Subject updateSubject(Long subjectId, Subject updatedSubject) {
        Optional<Subject> existingSubject = subjectRepository.findById(subjectId);
        
        if (existingSubject.isEmpty()) {
            throw new RuntimeException("Subject with ID " + subjectId + " not found");
        }
        
        Subject subject = existingSubject.get();
        
        subject.setSubjectName(updatedSubject.getSubjectName());
        subject.setDescription(updatedSubject.getDescription());
        
        if (!subject.getSubjectCode().equals(updatedSubject.getSubjectCode())) {
            if (subjectRepository.existsBySubjectCode(updatedSubject.getSubjectCode())) {
                throw new RuntimeException("Subject with code " + updatedSubject.getSubjectCode() + " already exists");
            }
            subject.setSubjectCode(updatedSubject.getSubjectCode());
        }
        
        return subjectRepository.save(subject);
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }
    
    public Optional<Subject> getSubjectById(Long subjectId) {
        return subjectRepository.findById(subjectId);
    }
    
    public Optional<Subject> getSubjectByCode(String subjectCode) {
        return subjectRepository.findBySubjectCode(subjectCode);
    }
    
    public Optional<Subject> getSubjectByName(String subjectName) {
        return subjectRepository.findBySubjectName(subjectName);
    }
}
