package com.example.evaluacion.services;

import com.example.evaluacion.dto.EvaluationDTO;
import java.util.List;

public interface EvaluationService {

    EvaluationDTO save(EvaluationDTO evaluationDTO);

    List<EvaluationDTO> findAll();

    EvaluationDTO findById(Long id);
}