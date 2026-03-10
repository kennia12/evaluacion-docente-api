package com.example.evaluacion.controller;

import com.example.evaluacion.entities.Questionnaire;
import com.example.evaluacion.services.QuestionnaireService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questionnaires")
public class QuestionnaireController {

    private final QuestionnaireService service;

    public QuestionnaireController(QuestionnaireService service) {
        this.service = service;
    }

    @PostMapping
    public Questionnaire create(@RequestBody Questionnaire questionnaire) {
        return service.save(questionnaire);
    }

    @GetMapping
    public List<Questionnaire> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Questionnaire findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Questionnaire update(@PathVariable Long id,
                                @RequestBody Questionnaire questionnaire) {
        return service.update(id, questionnaire);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}