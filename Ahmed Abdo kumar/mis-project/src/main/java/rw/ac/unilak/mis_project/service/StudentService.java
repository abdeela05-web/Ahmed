package rw.ac.unilak.mis_project.service;

import rw.ac.unilak.mis_project.entity.Student;
import java.util.List;

public interface StudentService {
    Student createStudent(Student student);
    Student getStudentById(int id);
    List<Student> getAllStudents();
    void deleteStudentById(int id);
    boolean existsByEmail(String email); // New method for email validation
}