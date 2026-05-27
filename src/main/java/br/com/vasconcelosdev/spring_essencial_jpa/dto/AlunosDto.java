package br.com.vasconcelosdev.spring_essencial_jpa.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AlunosDto {

    @NotBlank
    private String nome;

    @NotBlank
    private String email;
}
