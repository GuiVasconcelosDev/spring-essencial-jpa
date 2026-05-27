package br.com.vasconcelosdev.spring_essencial_jpa.database.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.vasconcelosdev.spring_essencial_jpa.database.model.AlunoEntity;

public interface iAlunoRepository extends JpaRepository<AlunoEntity, Integer> {

    Optional<AlunoEntity> findByEmail(String email);

    @Query(value = "SELECT a FROM AlunoEntity a JOIN FETCH a.avaliacoesFisica")
    Optional<AlunoEntity> findByIdFetch();
}
