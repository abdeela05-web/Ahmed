package rw.ac.unilak.mis_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rw.ac.unilak.mis_project.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
    // Cette interface hérite automatiquement de toutes les méthodes CRUD :
    // save(), findById(), findAll(), deleteById(), etc.
}