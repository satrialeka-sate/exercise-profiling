package com.advpro.profiling.tutorial.service;

import com.advpro.profiling.tutorial.model.Student;
import com.advpro.profiling.tutorial.model.StudentCourse;
import com.advpro.profiling.tutorial.repository.StudentCourseRepository;
import com.advpro.profiling.tutorial.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * @author muhammad.khadafi
 */
@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private StudentCourseRepository studentCourseRepository;

    public List<StudentCourse> getAllStudentsWithCourses() {
        // Optimized: Use JOIN FETCH to fetch all student-course associations with eager loading
        // This eliminates N+1 query problem - instead of 1 query for students + N queries for each student's courses,
        // we now do 1 JOIN FETCH query
        return studentCourseRepository.findAllWithStudentsAndCourses();
    }

    public Optional<Student> findStudentWithHighestGpa() {
        // Optimized: Use database query with ORDER BY and LIMIT instead of fetching all students
        // and computing max in application code. This is much faster as the database is better
        // suited for aggregations and filtering
        return studentRepository.findStudentWithHighestGpa();
    }

    public String joinStudentNames() {
        // Optimized: Use StringBuilder instead of string concatenation with +=
        // StringBuilder is more efficient because += creates a new String object on each iteration
        // StringBuilder reuses the same buffer, reducing memory allocation and garbage collection pressure
        List<String> studentNames = studentRepository.getAllStudentNames();
        if (studentNames.isEmpty()) {
            return "";
        }
        
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < studentNames.size(); i++) {
            result.append(studentNames.get(i));
            if (i < studentNames.size() - 1) {
                result.append(", ");
            }
        }
        return result.toString();
    }
}

