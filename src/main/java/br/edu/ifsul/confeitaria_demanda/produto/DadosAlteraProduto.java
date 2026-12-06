package br.edu.ifsul.confeitaria_demanda.produto;

import java.math.BigDecimal;
import java.util.Set;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record DadosAlteraProduto(
		@NotNull(message = "o id deve ser informado") Integer id,
		Integer categoriaId,
		@Size(min = 1, message = "informe ao menos um ingrediente") Set<@NotNull(message = "id de ingrediente invalido") Integer> ingredientesIds,
		@Pattern(regexp = ".*\\S.*", message = "o nome nao pode ser vazio") @Size(max = 120, message = "o nome deve ter no maximo 120 caracteres") String nome,
		String descricao,
		@PositiveOrZero(message = "o preco nao pode ser negativo") @Digits(integer = 7, fraction = 2, message = "o preco aceita ate 7 inteiros e 2 casas decimais") BigDecimal preco,
		TipoProduto tipo,
		@PositiveOrZero(message = "o estoque pronto nao pode ser negativo") Integer estoquePronto,
		@PositiveOrZero(message = "a antecedencia em dias nao pode ser negativa") Integer antecedenciaDias
		) {

}
