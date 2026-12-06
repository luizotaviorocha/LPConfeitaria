package br.edu.ifsul.confeitaria_demanda.produto;

import java.math.BigDecimal;
import java.util.Set;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record DadosCadastroProduto(
		@NotNull(message = "a categoria deve ser informada") Integer categoriaId,
		@NotEmpty(message = "informe ao menos um ingrediente") Set<@NotNull(message = "id de ingrediente invalido") Integer> ingredientesIds,
		@NotBlank(message = "o nome deve ser informado") @Size(max = 120, message = "o nome deve ter no maximo 120 caracteres") String nome,
		String descricao,
		@NotNull(message = "o preco deve ser informado") @PositiveOrZero(message = "o preco nao pode ser negativo") @Digits(integer = 7, fraction = 2, message = "o preco aceita ate 7 inteiros e 2 casas decimais") BigDecimal preco,
		TipoProduto tipo,
		@PositiveOrZero(message = "o estoque pronto nao pode ser negativo") Integer estoquePronto,
		@PositiveOrZero(message = "a antecedencia em dias nao pode ser negativa") Integer antecedenciaDias) {

}
