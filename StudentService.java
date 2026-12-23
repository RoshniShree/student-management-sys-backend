package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student addStudent(Student student) {
        student.setId(0);
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + id));
    }

    public Student updateStudent(int id, Student newStudent) {
        Student existingStudent = getStudentById(id);
        existingStudent.setName(newStudent.getName());
        existingStudent.setEmail(newStudent.getEmail());
        existingStudent.setCourse(newStudent.getCourse());
        existingStudent.setDepartment(newStudent.getDepartment());
        return repository.save(existingStudent);
    }

    public List<Student> getStudentsByCourse(String course) {
        return repository.findByCourse(course);
    }

    public List<Student> filterStudents(String course, String department) {
        return repository.filterStudents(course, department);
    }

    public void deleteStudent(int id) {
        Student student = getStudentById(id);
        repository.delete(student);
    }
}
