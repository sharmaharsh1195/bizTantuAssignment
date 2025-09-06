package com.bizTantuAssignment.bizTantuAssignment.Repository;

import com.bizTantuAssignment.bizTantuAssignment.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
    Optional<Student> findByEmail(String email);

    boolean existsByEmail(String email);
    



    @Query("SELECT DISTINCT s FROM Student s  JOIN FETCH s.subjects")
    List<Student> findAllStudentsWithSubjects();


}
