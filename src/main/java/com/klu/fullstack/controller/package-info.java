package com.klu.fullstack.controller;

import com.klu.fullstack.model.Course;
import com.klu.fullstack.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    // GET all courses
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        return ResponseEntity.ok(service.getAllCourses());
    }

    // GET course by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {
        return service.getCourseById(id)
                .map(course -> ResponseEntity.ok(course))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Course not found with ID: " + id));
    }

    // POST - Add course
    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course course) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addCourse(course));
    }

    // PUT - Update course
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        return service.updateCourse(id, course)
                .map(updatedCourse -> ResponseEntity.ok(updatedCourse))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Course not found with ID: " + id));
    }

    // DELETE - Delete course
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        boolean deleted = service.deleteCourse(id);
        if (deleted) return ResponseEntity.ok("Course deleted successfully.");
        else return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Course not found with ID: " + id);
    }

    // SEARCH courses by title
    @GetMapping("/search/{title}")
    public ResponseEntity<List<Course>> searchCourses(@PathVariable String title) {
        return ResponseEntity.ok(service.searchByTitle(title));
    }
}