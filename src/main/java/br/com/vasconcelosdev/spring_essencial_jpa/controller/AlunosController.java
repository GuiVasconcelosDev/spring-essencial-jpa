package br.com.vasconcelosdev.spring_essencial_jpa.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.vasconcelosdev.spring_essencial_jpa.database.model.AvaliacoesFisicasEntity;
import br.com.vasconcelosdev.spring_essencial_jpa.dto.AlunosDto;
import br.com.vasconcelosdev.spring_essencial_jpa.exception.BadRequest;
import br.com.vasconcelosdev.spring_essencial_jpa.exception.NotFoundException;
import br.com.vasconcelosdev.spring_essencial_jpa.service.AlunosService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/alunos")
@RequiredArgsConstructor
public class AlunosController {

    private final AlunosService alunosService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarAluno(@Valid @RequestBody AlunosDto alunoDto) throws BadRequest{
        alunosService.criarAluno(alunoDto);
    }

    @GetMapping("{alunoId}/avaliacao")
    @ResponseStatus(HttpStatus.OK)
    public AvaliacoesFisicasEntity getAvaliacaoFisica(@PathVariable Integer alunoId) throws NotFoundException {
        return alunosService.getAlunoAvaliacao(alunoId);
    }

    @DeleteMapping("{alunoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarAluno(@PathVariable Integer alunoId) throws Exception {
        alunosService.deletarAluno(alunoId);
    }
}
