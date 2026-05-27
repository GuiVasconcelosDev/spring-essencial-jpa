package br.com.vasconcelosdev.spring_essencial_jpa.database.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.vasconcelosdev.spring_essencial_jpa.database.model.ExerciciosEntity;

public interface iExercicioRepository extends JpaRepository<ExerciciosEntity, Integer> {

    List<ExerciciosEntity> findByGrupoMuscular(String grupoMuscular);
}
