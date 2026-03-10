package com.example.evaluacion.services;

import com.example.evaluacion.dto.EvaluationDTO;
import com.example.evaluacion.entities.Evaluation;
import com.example.evaluacion.entities.Student;
import com.example.evaluacion.entities.Teacher;
import com.example.evaluacion.entities.Questionnaire;
import com.example.evaluacion.mapper.EvaluationMapper;
import com.example.evaluacion.repositories.*;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EvaluationServiceImpl implements EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final QuestionnaireRepository questionnaireRepository;
    private final EvaluationMapper evaluationMapper;

    public EvaluationServiceImpl(
            EvaluationRepository evaluationRepository,
            StudentRepository studentRepository,
            TeacherRepository teacherRepository,
            QuestionnaireRepository questionnaireRepository,
            EvaluationMapper evaluationMapper) {

        this.evaluationRepository = evaluationRepository;
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.questionnaireRepository = questionnaireRepository;
        this.evaluationMapper = evaluationMapper;
    }

    @Override
    public EvaluationDTO save(EvaluationDTO dto) {

        Evaluation evaluation = new Evaluation();

        Student student = new Student();
        student.setId(dto.studentId());

        Teacher teacher = new Teacher();
        teacher.setId(dto.teacherId());

        Questionnaire questionnaire = new Questionnaire();
        questionnaire.setId(dto.questionnaireId());

        evaluation.setStudent(student);
        evaluation.setTeacher(teacher);
        evaluation.setQuestionnaire(questionnaire);
        evaluation.setScores(dto.scores());
        evaluation.setComment(dto.comment());

        Evaluation saved = evaluationRepository.save(evaluation);

        return evaluationMapper.toDTO(saved);
    }
    @Override
    public List<EvaluationDTO> findAll() {
        return evaluationRepository.findAll()
                .stream()
                .map(evaluationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EvaluationDTO findById(Long id) {

        Evaluation evaluation = evaluationRepository
                .findById(id)
                .orElseThrow();

        return evaluationMapper.toDTO(evaluation);
    }
}