package br.com.vasconcelosdev.spring_essencial_jpa.database.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.vasconcelosdev.spring_essencial_jpa.database.model.TreinosEntity;

public interface iTreinosRepository extends JpaRepository<TreinosEntity, Integer>{

    Optional<TreinosEntity> findByNomeAndAlunoId(String nome, Integer alunoId);

}
