package com.example.evaluacion.services;

import com.example.evaluacion.dto.StudentDTO;
import com.example.evaluacion.entities.Student;
import com.example.evaluacion.mapper.StudentMapper;
import com.example.evaluacion.repositories.StudentRepository;
import com.example.evaluacion.exceptions.NotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentRepository studentRepository,
                              StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    public StudentDTO save(StudentDTO studentDTO) {

        Student student = new Student();

        student.setName(studentDTO.name());
        student.setEmail(studentDTO.email());

        Student savedStudent = studentRepository.save(student);

        return new StudentDTO(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.getEmail()
        ); }

    @Override
    public List<StudentDTO> findAll() {

        return studentRepository.findAll()
                .stream()
                .map(student -> new StudentDTO(
                        student.getId(),
                        student.getName(),
                        student.getEmail()
                ))                .collect(Collectors.toList());
    }

    @Override
    public StudentDTO findById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found"));

        return studentMapper.toDTO(student);
    }

    @Override
    public StudentDTO update(Long id, StudentDTO studentDTO) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found"));

        student.setName(studentDTO.name());
        student.setEmail(studentDTO.email());

        Student updated = studentRepository.save(student);

        return studentMapper.toDTO(updated);
    }

    @Override
    public void delete(Long id) {

        if (!studentRepository.existsById(id)) {
            throw new NotFoundException("Student not found");
        }

        studentRepository.deleteById(id);
    }
}