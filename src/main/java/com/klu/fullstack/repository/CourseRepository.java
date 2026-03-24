package com.klu.fullstack.repository;

import com.klu.fullstack.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // JpaRepository already provides CRUD methods:
    // save(), findById(), findAll(), deleteById(), etc.
}