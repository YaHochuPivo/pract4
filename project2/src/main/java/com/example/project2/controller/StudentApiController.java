package com.example.project2.controller;

import com.example.project2.model.StudentModel;
import com.example.project2.service.InMemoryStudentImpl;
import com.example.project2.service.StudentService;
import com.example.project2.service.StudentServiceImpl;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/api/student")
public class StudentApiController {

    private final StudentService studentService;

    public StudentApiController(StudentServiceImpl studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public Page<StudentModel> getAllStudents(@RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "10") int size,
                                             @RequestParam(defaultValue = "id") String sort,
                                             @RequestParam(defaultValue = "asc") String dir,
                                             @RequestParam(required = false) String q) {
        Sort.Direction direction = dir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort));
        return (q != null && !q.isBlank()) ? studentService.search(q, pageable) : studentService.findAll(pageable);
    }

    @PostMapping
    public StudentModel createStudent(@RequestBody StudentModel student) {
        return studentService.createStudent(student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean hard) {
         if (hard) studentService.deleteStudent(id); else studentService.softDeleteStudent(id);
    }
}
