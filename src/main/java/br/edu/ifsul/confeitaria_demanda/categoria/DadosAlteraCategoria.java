package br.edu.ifsul.confeitaria_demanda.categoria;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record DadosAlteraCategoria(
		@NotNull(message = "o id deve ser informado") Integer id,
		@Pattern(regexp = ".*\\S.*", message = "o nome nao pode ser vazio") @Size(max = 80, message = "o nome deve ter no maximo 80 caracteres") String nome,
		@Size(max = 200, message = "a descricao deve ter no maximo 200 caracteres") String descricao,
		@DecimalMin(value = "0.0", message = "a margem de lucro deve ser no minimo 0")
		@DecimalMax(value = "100.0", message = "a margem de lucro deve ser no maximo 100")
		@Digits(integer = 3, fraction = 2, message = "a margem de lucro aceita ate 2 casas decimais") BigDecimal margemLucro
		) {

}
