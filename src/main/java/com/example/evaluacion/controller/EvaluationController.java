package com.example.evaluacion.controller;

import com.example.evaluacion.dto.EvaluationDTO;
import com.example.evaluacion.services.EvaluationService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/evaluations")
public class EvaluationController {

    private final EvaluationService evaluationService;

    public EvaluationController(EvaluationService evaluationService) {
        this.evaluationService = evaluationService;
    }

    @PostMapping
    public EvaluationDTO create(@RequestBody EvaluationDTO evaluationDTO) {
        return evaluationService.save(evaluationDTO);
    }

    @GetMapping
    public List<EvaluationDTO> getAll() {
        return evaluationService.findAll();
    }

    @GetMapping("/{id}")
    public EvaluationDTO getById(@PathVariable Long id) {
        return evaluationService.findById(id);
    }
}