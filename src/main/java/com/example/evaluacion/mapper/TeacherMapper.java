package com.example.evaluacion.mapper;

import com.example.evaluacion.dto.TeacherDTO;
import com.example.evaluacion.entities.Teacher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    Teacher toEntity(TeacherDTO dto);

    TeacherDTO toDTO(Teacher entity);

}