package br.com.vasconcelosdev.spring_essencial_jpa.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExercicioDto {

    @NotBlank
    private String nome;

    @NotBlank
    private String grupoMuscular;


}
