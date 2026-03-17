package controller;

import Student;
import StudentNotFoundException;
import InvalidInputException;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    // Sample data
    private static List<Student> students = new ArrayList<>();
    static {
        students.add(new Student(1, "Alice", "Math"));
        students.add(new Student(2, "Bob", "Physics"));
        students.add(new Student(3, "Charlie", "Chemistry"));
    }

    // Get student by ID
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;
        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Student ID must be a number");
        }

        return students.stream()
                .filter(s -> s.getId() == studentId)
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + studentId + " not found"));
    }
}