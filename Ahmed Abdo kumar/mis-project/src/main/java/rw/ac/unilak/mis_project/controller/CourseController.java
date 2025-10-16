package rw.ac.unilak.mis_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.unilak.mis_project.entity.Course;
import rw.ac.unilak.mis_project.service.CourseService;

import java.util.List;

@RequestMapping("course")
@RestController
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping("create")
    public ResponseEntity<?> createCourse(@RequestBody Course course) {
        try {
            Course newCourse = courseService.createCourse(course);
            return ResponseEntity.ok(newCourse);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating course: " + e.getMessage());
        }
    }

    @GetMapping("find-all")
    public ResponseEntity<?> getAllCourses() {
        try {
            List<Course> courses = courseService.getAllCourses();
            return ResponseEntity.ok(courses);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error retrieving courses: " + e.getMessage());
        }
    }

    @GetMapping("find/{courseId}")
    public ResponseEntity<?> getCourseById(@PathVariable Long courseId) {
        try {
            Course course = courseService.getCourseById(courseId);
            if (course != null) {
                return ResponseEntity.ok(course);
            } else {
                return ResponseEntity.badRequest().body("Course not found");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error retrieving course: " + e.getMessage());
        }
    }

    @PutMapping("update/{courseId}")
    public ResponseEntity<?> updateCourse(@PathVariable Long courseId, @RequestBody Course course) {
        try {
            Course updatedCourse = courseService.updateCourse(courseId, course);
            if (updatedCourse != null) {
                return ResponseEntity.ok(updatedCourse);
            } else {
                return ResponseEntity.badRequest().body("Course not found");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating course: " + e.getMessage());
        }
    }

    @DeleteMapping("delete/{courseId}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long courseId) {
        try {
            Course existingCourse = courseService.getCourseById(courseId);
            if (existingCourse == null) {
                return ResponseEntity.badRequest().body("Course not found");
            }
            courseService.deleteCourseById(courseId);
            return ResponseEntity.ok("Course deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting course: " + e.getMessage());
        }
    }
}