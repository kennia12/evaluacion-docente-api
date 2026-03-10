package com.example.evaluacion.dto;
public record EvaluationDTO(
        Long studentId,
        Long teacherId,
        Long questionnaireId,
        Double scores,
        String comment
) {}