package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    // Add student
    public Student addStudent(Student student) {
        return repo.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // Get student by ID
    public Student getStudentById(int id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Student not found with ID: " + id
                        )
                );
    }

    // Update student
    public Student updateStudent(int id, Student newStudent) {

        Student oldStudent = getStudentById(id);

        oldStudent.setName(newStudent.getName());
        oldStudent.setEmail(newStudent.getEmail());
        oldStudent.setCourse(newStudent.getCourse());

        return repo.save(oldStudent);
    }

    // Delete student
    public String deleteStudent(int id) {

        Student student = getStudentById(id);

        repo.delete(student);

        return "Student deleted successfully";
    }
}
