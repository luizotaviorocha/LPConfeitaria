package br.edu.ifsul.confeitaria_demanda.ingrediente;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record DadosAlteraIngrediente(
		@NotNull(message = "o id deve ser informado") Integer id,
		@Pattern(regexp = ".*\\S.*", message = "o nome nao pode ser vazio") @Size(max = 100, message = "o nome deve ter no maximo 100 caracteres") String nome,
		@Pattern(regexp = ".*\\S.*", message = "a unidade nao pode ser vazia") @Size(max = 20, message = "a unidade deve ter no maximo 20 caracteres") String unidade,
		@PositiveOrZero(message = "a quantidade nao pode ser negativa") Integer quantidade,
		@PositiveOrZero(message = "o minimo de estoque nao pode ser negativo") Double minimo,
		@PositiveOrZero(message = "o custo nao pode ser negativo") Double custo,
		@FutureOrPresent(message = "a validade nao pode ser uma data passada") LocalDate validade
		) {

}
