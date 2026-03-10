package com.example.evaluacion.services;

import com.example.evaluacion.dto.TeacherDTO;
import com.example.evaluacion.entities.Teacher;
import com.example.evaluacion.mapper.TeacherMapper;
import com.example.evaluacion.repositories.TeacherRepository;
import com.example.evaluacion.exceptions.NotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    public TeacherServiceImpl(TeacherRepository teacherRepository,
                              TeacherMapper teacherMapper) {
        this.teacherRepository = teacherRepository;
        this.teacherMapper = teacherMapper;
    }

    @Override
    public TeacherDTO save(TeacherDTO teacherDTO) {

        Teacher teacher = teacherMapper.toEntity(teacherDTO);

        Teacher saved = teacherRepository.save(teacher);

        return teacherMapper.toDTO(saved);
    }

    @Override
    public List<TeacherDTO> findAll() {

        return teacherRepository.findAll()
                .stream()
                .map(teacherMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TeacherDTO findById(Long id) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Teacher not found"));

        return teacherMapper.toDTO(teacher);
    }

    @Override
    public TeacherDTO update(Long id, TeacherDTO teacherDTO) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Teacher not found"));

        teacher.setName(teacherDTO.name());
        teacher.setEmail(teacherDTO.email());

        Teacher updated = teacherRepository.save(teacher);

        return teacherMapper.toDTO(updated);
    }

    @Override
    public void delete(Long id) {

        if (!teacherRepository.existsById(id)) {
            throw new NotFoundException("Teacher not found");
        }

        teacherRepository.deleteById(id);
    }
}