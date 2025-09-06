package com.bizTantuAssignment.bizTantuAssignment.Repository;

import com.bizTantuAssignment.bizTantuAssignment.Entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {

    Optional<Subject> findBySubjectCode(String subjectCode);

    Optional<Subject> findBySubjectName(String subjectName);

    boolean existsBySubjectCode(String subjectCode);

    boolean existsBySubjectName(String subjectName);

    @Query("SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END FROM Subject subj JOIN subj.students s WHERE subj.subjectId = :subjectId")
    boolean hasAssignedStudents(@Param("subjectId") Long subjectId);

}
