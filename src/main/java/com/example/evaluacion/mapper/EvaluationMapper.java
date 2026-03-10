package com.example.evaluacion.mapper;

import com.example.evaluacion.dto.EvaluationDTO;
import com.example.evaluacion.entities.Evaluation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EvaluationMapper {

    @Mapping(source = "student.id", target = "studentId")
    @Mapping(source = "teacher.id", target = "teacherId")
    @Mapping(source = "questionnaire.id", target = "questionnaireId")
    EvaluationDTO toDTO(Evaluation evaluation);

}