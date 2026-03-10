package com.example.evaluacion.controller;

import com.example.evaluacion.dto.TeacherDTO;
import com.example.evaluacion.services.TeacherService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping
    public TeacherDTO create(@RequestBody TeacherDTO teacherDTO) {
        return teacherService.save(teacherDTO);
    }

    @GetMapping
    public List<TeacherDTO> getAll() {
        return teacherService.findAll();
    }

    @GetMapping("/{id}")
    public TeacherDTO getById(@PathVariable Long id) {
        return teacherService.findById(id);
    }

    @PutMapping("/{id}")
    public TeacherDTO update(@PathVariable Long id,
                             @RequestBody TeacherDTO teacherDTO) {
        return teacherService.update(id, teacherDTO);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        teacherService.delete(id);
    }
}