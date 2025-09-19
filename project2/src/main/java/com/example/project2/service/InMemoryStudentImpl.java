package com.example.project2.service;

import com.example.project2.model.StudentModel;
import com.example.project2.repository.InMemoryStudentDAO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;


@Service
public class InMemoryStudentImpl implements StudentService {

    private final InMemoryStudentDAO studentRepository;

    public InMemoryStudentImpl(InMemoryStudentDAO studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentModel> findAllStudent() {
        return studentRepository.findAllStudent();
    }

    @Override
    public StudentModel createStudent(StudentModel student) {
        return studentRepository.createStudent(student);
    }

    @Override
    public StudentModel updateStudent(StudentModel student) {
        return studentRepository.updateStudent(student);
    }

    @Override
    public StudentModel findStudentById(Long id) {
        return studentRepository.findStudentById(id);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteStudent(id);
    }

    @Override
    public void softDeleteStudent(Long id) {
        StudentModel s = studentRepository.findStudentById(id);
        if (s != null) {
            s.setDeleted(true);
            studentRepository.updateStudent(s);
        }
    }

    @Override
    public Page<StudentModel> findAll(Pageable pageable) {
        List<StudentModel> active = studentRepository.findAllStudent()
                .stream()
                .filter(s -> !s.isDeleted())
                .toList();
        int start = Math.min((int) (pageable.getOffset()), active.size());
        int end = Math.min(start + pageable.getPageSize(), active.size());
        List<StudentModel> content = active.subList(start, end);
        return new PageImpl<>(content, pageable, active.size());
    }

    @Override
    public Page<StudentModel> search(String query, Pageable pageable) {
        String q = query == null ? "" : query.toLowerCase(Locale.ROOT);
        List<StudentModel> filtered = studentRepository.findAllStudent()
                .stream()
                .filter(s -> !s.isDeleted())
                .filter(s ->
                        (s.getName() != null && s.getName().toLowerCase(Locale.ROOT).contains(q)) ||
                        (s.getEmail() != null && s.getEmail().toLowerCase(Locale.ROOT).contains(q))
                )
                .toList();
        int start = Math.min((int) (pageable.getOffset()), filtered.size());
        int end = Math.min(start + pageable.getPageSize(), filtered.size());
        List<StudentModel> content = filtered.subList(start, end);
        return new PageImpl<>(content, pageable, filtered.size());
    }
}
