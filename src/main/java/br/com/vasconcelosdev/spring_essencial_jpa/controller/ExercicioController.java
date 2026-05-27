package br.com.vasconcelosdev.spring_essencial_jpa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.vasconcelosdev.spring_essencial_jpa.database.model.ExerciciosEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.dto.ExercicioDto;
import br.com.vasconcelosdev.spring_essencial_jpa.service.ExercicioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/exercicios")
@RequiredArgsConstructor
public class ExercicioController {

    private final ExercicioService exercicioService;

    @GetMapping
    public List<ExerciciosEntity> listasExercicios() {
        return exercicioService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void saveExercicio(@Valid @RequestBody ExercicioDto exercicioDto){
        exercicioService.save(exercicioDto);
    }
}
