package br.com.vasconcelosdev.spring_essencial_jpa.database.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;

import br.com.vasconcelosdev.spring_essencial_jpa.database.model.AvaliacoesFisicasEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.dto.AvaliacoesFisicasProjection;

public interface iAvaliacoesFisicasRepository extends JpaRepository<AvaliacoesFisicasEntity, Integer> {

    @NativeQuery(value = """
        SELECT a.id AS idAluno,
               a.nome AS nomeAluno,
               af.id AS idAvaliacao,
               af.peso AS peso,
               af.altura AS altura,
               af.percentual_gordura_corporal AS percentualGorduraCorporal
        FROM tb_avaliacoes_fisicas af
        INNER JOIN alunos a
        ON a.avaliacao_fisica_id = af.id
            """)
    List<AvaliacoesFisicasProjection> getAllAvaliacoes();

    @NativeQuery(value = """
        SELECT a.id AS idAluno,
               a.nome AS nomeAluno,
               af.id AS idAvaliacao,
               af.peso AS peso,
               af.altura AS altura,
               af.percentual_gordura_corporal AS percentualGorduraCorporal
        FROM tb_avaliacoes_fisicas af
        INNER JOIN alunos a
        ON a.avaliacao_fisica_id = af.id
            """,
            countQuery = """
                    SELECT count(af.id)
                    FROM avaliacoes_fisicas af
                    INNER JOIN alunos a
                    ON a.avaliacao_fisica_id = af.id
                    """)
    Page<AvaliacoesFisicasProjection> getAllAvaliacoesPage(Pageable pageable);

}
