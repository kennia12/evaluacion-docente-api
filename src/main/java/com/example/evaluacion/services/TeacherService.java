package com.example.evaluacion.services;

import com.example.evaluacion.dto.TeacherDTO;
import java.util.List;

public interface TeacherService {

    TeacherDTO save(TeacherDTO teacherDTO);

    List<TeacherDTO> findAll();

    TeacherDTO findById(Long id);

    TeacherDTO update(Long id, TeacherDTO teacherDTO);

    void delete(Long id);
}