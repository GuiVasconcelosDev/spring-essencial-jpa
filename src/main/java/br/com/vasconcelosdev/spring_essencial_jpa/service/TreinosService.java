package br.com.vasconcelosdev.spring_essencial_jpa.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

import br.com.vasconcelosdev.spring_essencial_jpa.database.model.AlunoEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.database.model.ExerciciosEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.database.model.TreinosEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.database.repository.iAlunoRepository;
import br.com.vasconcelosdev.spring_essencial_jpa.database.repository.iExercicioRepository;
import br.com.vasconcelosdev.spring_essencial_jpa.database.repository.iTreinosRepository;
import br.com.vasconcelosdev.spring_essencial_jpa.dto.TreinoDto;
import br.com.vasconcelosdev.spring_essencial_jpa.exception.BadRequest;
import br.com.vasconcelosdev.spring_essencial_jpa.exception.NotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TreinosService {

    private final iAlunoRepository alunoRepository;
    private final iExercicioRepository exercicioRepository;
    private final iTreinosRepository treinosRepository;

    public void criarTreino(TreinoDto treinoDto) throws NotFoundException, BadRequest{
        Set<ExerciciosEntity> exercicios = new HashSet<>();
        AlunoEntity aluno = alunoRepository.findById(treinoDto.getAlunoId())
            .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        TreinosEntity treino = treinosRepository.findByNomeAndAlunoId(treinoDto.getNome(), treinoDto.getAlunoId())
            .orElse(null);

        if (treino != null) {
            throw new BadRequest("Já existe um treino com esse nome para esse aluno");
        }

        for (Integer exercicioId : treinoDto.getExerciciosIds()) {
            ExerciciosEntity exercicio = exercicioRepository.findById(exercicioId)
                .orElseThrow(() -> new NotFoundException("Exercicio não encontrado"));

            exercicios.add(exercicio);
        }
        treino = TreinosEntity.builder()
            .nome(treinoDto.getNome())
            .aluno(aluno)
            .exercicios(exercicios)        
            .build();

        treinosRepository.save(treino);
    }
}
