package com.example.evaluacion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.evaluacion.entities.Answer;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
}