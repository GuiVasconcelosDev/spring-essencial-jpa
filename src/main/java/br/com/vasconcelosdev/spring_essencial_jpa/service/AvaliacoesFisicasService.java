package br.com.vasconcelosdev.spring_essencial_jpa.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import br.com.vasconcelosdev.spring_essencial_jpa.database.model.AlunoEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.database.model.AvaliacoesFisicasEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.database.repository.iAlunoRepository;
import br.com.vasconcelosdev.spring_essencial_jpa.database.repository.iAvaliacoesFisicasRepository;
import br.com.vasconcelosdev.spring_essencial_jpa.dto.AvaliacaoFisicaDto;
import br.com.vasconcelosdev.spring_essencial_jpa.dto.AvaliacoesFisicasProjection;
import br.com.vasconcelosdev.spring_essencial_jpa.exception.BadRequest;
import br.com.vasconcelosdev.spring_essencial_jpa.exception.NotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AvaliacoesFisicasService {

    private final iAlunoRepository alunoRepository;
    private final iAvaliacoesFisicasRepository avaliacoesFisicasRepository;

    public void criarAvaliacao(AvaliacaoFisicaDto avaliacaoFisicaDto) throws NotFoundException, BadRequest{
       AlunoEntity aluno = alunoRepository.findById(avaliacaoFisicaDto.getAlunoId())
            .orElseThrow(() -> new NotFoundException("Aluno não encontrado!"));

    
        AvaliacoesFisicasEntity avaliacaoFisica = aluno.getAvaliacoesFisica();
        if (avaliacaoFisica != null) {
            throw new BadRequest("Avaliação fisica já cadastrada para este aluno");
        }

        avaliacaoFisica = AvaliacoesFisicasEntity.builder()
            .peso(avaliacaoFisicaDto.getPeso())
            .altura(avaliacaoFisicaDto.getAltura())
            .porcentagemGorduraCorporal(avaliacaoFisicaDto.getPercentualGorduraCorporal())
            .build();

        aluno.setAvaliacoesFisica(avaliacaoFisica);
        alunoRepository.save(aluno);
        
    }

    public List<AvaliacoesFisicasProjection> getAllAvaliacoes() {
        return avaliacoesFisicasRepository.getAllAvaliacoes();
    }

    public Page<AvaliacoesFisicasProjection> getAllAvaliacoesPage(Integer page, Integer size) {

        avaliacoesFisicasRepository.findAll(Sort.by("id").descending());

        return avaliacoesFisicasRepository.getAllAvaliacoesPage(PageRequest.of(page, size));

    }
}
