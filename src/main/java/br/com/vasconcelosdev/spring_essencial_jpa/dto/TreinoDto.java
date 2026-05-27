package br.com.vasconcelosdev.spring_essencial_jpa.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class TreinoDto {

    private Integer alunoId;
    private String nome;
    private List<Integer> exerciciosIds;
}
