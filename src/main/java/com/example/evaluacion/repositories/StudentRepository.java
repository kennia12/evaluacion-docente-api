package com.example.evaluacion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.evaluacion.entities.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}