package com.java.springbootbasics.repository;

import com.java.springbootbasics.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
