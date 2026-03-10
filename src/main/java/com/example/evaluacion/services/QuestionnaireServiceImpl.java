package com.example.evaluacion.services;

import com.example.evaluacion.entities.Questionnaire;
import com.example.evaluacion.repositories.QuestionnaireRepository;
import com.example.evaluacion.exceptions.NotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionnaireServiceImpl implements QuestionnaireService {

    private final QuestionnaireRepository repository;

    public QuestionnaireServiceImpl(QuestionnaireRepository repository) {
        this.repository = repository;
    }

    @Override
    public Questionnaire save(Questionnaire questionnaire) {
        return repository.save(questionnaire);
    }

    @Override
    public List<Questionnaire> findAll() {
        return repository.findAll();
    }

    @Override
    public Questionnaire findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Questionnaire not found"));
    }

    @Override
    public Questionnaire update(Long id, Questionnaire questionnaire) {

        Questionnaire existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Questionnaire not found"));

        existing.setTitle(questionnaire.getTitle());

        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}