package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByCourse(String course);

    @Query(value = "SELECT * FROM students WHERE course = :course AND department = :department",
           nativeQuery = true)
    List<Student> filterStudents(@Param("course") String course,
                                 @Param("department") String department);
}
