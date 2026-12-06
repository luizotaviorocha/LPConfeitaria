package br.edu.ifsul.confeitaria_demanda.ingrediente;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record DadosCadastroIngrediente(
		@NotBlank(message = "o nome deve ser informado") @Size(max = 100, message = "o nome deve ter no maximo 100 caracteres") String nome,
		@NotBlank(message = "a unidade deve ser informada") @Size(max = 20, message = "a unidade deve ter no maximo 20 caracteres") String unidade,
		@PositiveOrZero(message = "a quantidade nao pode ser negativa") Integer quantidade,
		@NotNull(message = "o minimo de estoque deve ser informado") @PositiveOrZero(message = "o minimo de estoque nao pode ser negativo") Double minimo,
		@NotNull(message = "o custo deve ser informado") @PositiveOrZero(message = "o custo nao pode ser negativo") Double custo,
		@NotNull(message = "a validade deve ser informada") @FutureOrPresent(message = "a validade nao pode ser uma data passada") LocalDate validade)
{

}
