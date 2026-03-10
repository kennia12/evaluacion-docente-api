package com.example.evaluacion.dto;

import java.util.List;

public record QuestionnaireDTO(
        Long id,
        String title,
        List<QuestionDTO> questions
) {}