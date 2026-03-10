package com.example.evaluacion.mapper;

import com.example.evaluacion.dto.StudentDTO;
import com.example.evaluacion.entities.Student;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    Student toEntity(StudentDTO dto);

    StudentDTO toDTO(Student entity);
}