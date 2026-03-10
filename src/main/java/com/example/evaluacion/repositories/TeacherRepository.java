package com.example.evaluacion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.evaluacion.entities.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}