package com.example.evaluacion.services;

import com.example.evaluacion.entities.Questionnaire;
import java.util.List;

public interface QuestionnaireService {

    Questionnaire save(Questionnaire questionnaire);

    List<Questionnaire> findAll();

    Questionnaire findById(Long id);

    Questionnaire update(Long id, Questionnaire questionnaire);

    void delete(Long id);

}