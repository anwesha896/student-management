package com.anwesha.student_management.repository;

import com.anwesha.student_management.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}