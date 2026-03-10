package com.example.evaluacion.services;

import com.example.evaluacion.dto.StudentDTO;
import java.util.List;

public interface StudentService {

    StudentDTO save(StudentDTO studentDTO);

    List<StudentDTO> findAll();

    StudentDTO findById(Long id);

    StudentDTO update(Long id, StudentDTO studentDTO);

    void delete(Long id);
}