package com.example.evaluacion.dto;

public record QuestionDTO(
        Long id,
        String text,
        int maxScore
) {}