package com.anwesha.student_management.service;

import com.anwesha.student_management.Student;
import com.anwesha.student_management.repository.StudentRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Add a student
    public String addStudent(Student student) {
        studentRepository.save(student);
        return "Student added successfully!";
    }

    // Search student by ID
    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Delete a student
    public String deleteStudent(int id) {
        Student student = studentRepository.findById(id).orElse(null);

        if (student != null) {
            studentRepository.delete(student);
            return "Student deleted successfully!";
        }

        return "Student not found!";
    }

    // Update a student
    public String updateStudent(int id, Student updatedStudent) {
        Student student = studentRepository.findById(id).orElse(null);

        if (student != null) {
            student.setName(updatedStudent.getName());
            student.setCourse(updatedStudent.getCourse());
            studentRepository.save(student);
            return "Student updated successfully!";
        }

        return "Student not found!";
    }
}