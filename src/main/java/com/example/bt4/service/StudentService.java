package com.example.bt4.service;

import com.example.bt4.exception.StudentNotFoundException;
import com.example.bt4.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentService.class);

    private final List<Student> students = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public StudentService() {
        students.add(new Student(idGenerator.getAndIncrement(), "SV001", "Nguyen Van A", "IT", 3.5));
        students.add(new Student(idGenerator.getAndIncrement(), "SV002", "Tran Thi B", "Business", 3.2));
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student getStudentById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    log.warn("Student not found with id: {}", id);
                    return new StudentNotFoundException(id);
                });
    }

    public Student addStudent(Student student) {
        student.setId(idGenerator.getAndIncrement());
        students.add(student);
        return student;
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                updatedStudent.setId(id);
                students.set(i, updatedStudent);
                return updatedStudent;
            }
        }
        log.warn("Student not found with id: {}", id);
        throw new StudentNotFoundException(id);
    }

    public void deleteStudent(Long id) {
        boolean removed = students.removeIf(s -> s.getId().equals(id));
        if (!removed) {
            log.warn("Student not found with id: {}", id);
            throw new StudentNotFoundException(id);
        }
    }
}
