package com.example.project2.service;

import com.example.project2.model.StudentModel;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {
    List<StudentModel> findAllStudent();
    StudentModel createStudent(StudentModel student);
    StudentModel updateStudent(StudentModel student);
    StudentModel findStudentById(Long id);
    void deleteStudent(Long id); // физическое удаление
    void softDeleteStudent(Long id); // мягкое удаление
    Page<StudentModel> findAll(Pageable pageable);
    Page<StudentModel> search(String query, Pageable pageable);
}
