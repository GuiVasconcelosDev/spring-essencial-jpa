package br.com.vasconcelosdev.spring_essencial_jpa.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.vasconcelosdev.spring_essencial_jpa.database.model.AlunoEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.database.model.AvaliacoesFisicasEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.database.model.TreinosEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.database.repository.iAlunoRepository;
import br.com.vasconcelosdev.spring_essencial_jpa.database.repository.iAvaliacoesFisicasRepository;
import br.com.vasconcelosdev.spring_essencial_jpa.database.repository.iTreinosRepository;
import br.com.vasconcelosdev.spring_essencial_jpa.dto.AlunosDto;
import br.com.vasconcelosdev.spring_essencial_jpa.exception.BadRequest;
import br.com.vasconcelosdev.spring_essencial_jpa.exception.NotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlunosService {

    private final iAvaliacoesFisicasRepository avaliacoesFisicasRepository;
    private final iTreinosRepository treinosRepository;
    private final iAlunoRepository alunoRepository;

    public void criarAluno(AlunosDto alunosDto) throws BadRequest {
        AlunoEntity aluno = alunoRepository.findByEmail(alunosDto.getEmail())
            .orElse(null);

        if (aluno != null) {
            throw new BadRequest("Aluno já cadastrado com este email");
        }

        alunoRepository.save(AlunoEntity.builder()
            .nome(alunosDto.getNome())
            .email(alunosDto.getEmail())
            .build());
    }

    public AvaliacoesFisicasEntity getAlunoAvaliacao(Integer alunoId) throws NotFoundException{
        AlunoEntity aluno = alunoRepository.findById(alunoId)
            .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        AvaliacoesFisicasEntity avaliacao = aluno.getAvaliacoesFisica();
        if (avaliacao == null) {
            throw new NotFoundException("Avaliação fisisca não para este aluno");
        }
        return avaliacao;
    }

    @Transactional(rollbackFor =  Exception.class)
    public void deletarAluno(Integer alunoId) throws Exception {
        AlunoEntity aluno = alunoRepository.findById(alunoId)
            .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        List<Integer> treinosAlunosIds = aluno.getTreinos().stream()
            .map(TreinosEntity::getId)
            .toList();
        treinosRepository.deleteAllById(treinosAlunosIds);

        alunoRepository.deleteById(alunoId);

        if(1 == 1) {
            throw new RuntimeException("Erro ao deletar aluno");
        }

        avaliacoesFisicasRepository.deleteById(aluno.getAvaliacoesFisica().getId());
    }
}
