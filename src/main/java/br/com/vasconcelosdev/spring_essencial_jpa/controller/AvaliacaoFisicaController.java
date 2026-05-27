package br.com.vasconcelosdev.spring_essencial_jpa.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.vasconcelosdev.spring_essencial_jpa.dto.AvaliacaoFisicaDto;
import br.com.vasconcelosdev.spring_essencial_jpa.dto.AvaliacoesFisicasProjection;
import br.com.vasconcelosdev.spring_essencial_jpa.exception.BadRequest;
import br.com.vasconcelosdev.spring_essencial_jpa.exception.NotFoundException;
import br.com.vasconcelosdev.spring_essencial_jpa.service.AvaliacoesFisicasService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/avaliacoes")
@RequiredArgsConstructor
public class AvaliacaoFisicaController {

    private final AvaliacoesFisicasService avaliacoesFisicasService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarAvaliacaoFisica(@Valid @RequestBody AvaliacaoFisicaDto avaliacaoFisicaDto) throws NotFoundException, BadRequest {
        avaliacoesFisicasService.criarAvaliacao(avaliacaoFisicaDto);

    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<AvaliacoesFisicasProjection> getAllAvaliacoes() {
        return avaliacoesFisicasService.getAllAvaliacoes();
    }

    @GetMapping("/page/{page}/size/{size}")
    @ResponseStatus(HttpStatus.OK)
    public Page<AvaliacoesFisicasProjection> getAllAvaliacoesPageable(@PathVariable Integer page, @PathVariable Integer size) {
        return avaliacoesFisicasService.getAllAvaliacoesPage(page, size);
    }
}
