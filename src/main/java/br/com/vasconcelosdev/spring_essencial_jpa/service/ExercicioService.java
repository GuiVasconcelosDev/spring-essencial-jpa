package br.com.vasconcelosdev.spring_essencial_jpa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.vasconcelosdev.spring_essencial_jpa.database.model.ExerciciosEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.database.repository.iExercicioRepository;
import br.com.vasconcelosdev.spring_essencial_jpa.dto.ExercicioDto;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExercicioService {

    private final iExercicioRepository exercicioRepository;

    public List<ExerciciosEntity> findAll() {
        return exercicioRepository.findAll();
    }

    public void save(ExercicioDto exercicioDto){
        exercicioRepository.save(ExerciciosEntity.builder()
            .nome(exercicioDto.getNome())
            .grupoMuscular(exercicioDto.getGrupoMuscular())
            .build());
            
    }
}
