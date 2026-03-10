package com.example.evaluacion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.evaluacion.entities.Evaluation;

public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
}