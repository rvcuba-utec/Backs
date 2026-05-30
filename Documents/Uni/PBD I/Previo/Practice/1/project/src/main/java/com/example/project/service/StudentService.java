package com.example.project.service;

import com.example.project.model.Student;
import com.example.project.repository.StudentRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository _repository) {
        this.repository = _repository;
    }

    // GET
    public Student getStudent(Long id) {
        return repository.findById(id).get();
    }

    public List<Student> getAll() {
        return repository.findAll();
    }

    // CREATE
    public Student createStudent(String _name, String _email) {
        Student newStudent = new Student(_name, _email);
        return repository.save(newStudent);
    }

    // UPDATE
    public Student updateStudent(Long id, Student student) {
        Student existing = repository.findById(id).get();
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        return repository.save(existing);
    }

    // DELETE
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
