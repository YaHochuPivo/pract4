package com.example.project2.service;

import com.example.project2.model.StudentDetail;
import com.example.project2.repository.StudentDetailRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentDetailServiceImpl implements StudentDetailService {

    private final StudentDetailRepository repository;

    public StudentDetailServiceImpl(StudentDetailRepository repository) { this.repository = repository; }

    @Override
    public List<StudentDetail> findAll() { return repository.findAll(); }

    @Override
    public StudentDetail create(StudentDetail d) { return repository.save(d); }

    @Override
    public StudentDetail update(StudentDetail d) { return repository.save(d); }

    @Override
    public StudentDetail findById(Long id) { return repository.findById(id).orElse(null); }

    @Override
    public void delete(Long id) { repository.deleteById(id); }
}


