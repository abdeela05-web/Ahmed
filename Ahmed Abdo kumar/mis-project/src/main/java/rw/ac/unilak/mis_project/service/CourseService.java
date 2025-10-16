package rw.ac.unilak.mis_project.service;

import rw.ac.unilak.mis_project.entity.Course;
import java.util.List;

public interface CourseService {
    Course createCourse(Course course);
    Course getCourseById(Long id);
    List<Course> getAllCourses();
    Course updateCourse(Long id, Course course);
    void deleteCourseById(Long id);
}