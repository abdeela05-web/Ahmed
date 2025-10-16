package rw.ac.unilak.mis_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import rw.ac.unilak.mis_project.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    // Custom query to check if email exists
    @Query("SELECT COUNT(s) > 0 FROM Student s WHERE s.email = :email")
    boolean existsByEmail(@Param("email") String email);
}