package br.edu.ifsul.confeitaria_demanda.produto;

import java.math.BigDecimal;
import java.util.List;

import br.edu.ifsul.confeitaria_demanda.ingrediente.Ingrediente;

public record DadosListagemProduto(Integer id, String nome, BigDecimal preco, TipoProduto tipo,
		Integer estoquePronto, Integer antecedenciaDias, String categoria, List<String> ingredientes) {
	public DadosListagemProduto(Produto p) {
		this(p.getId(), p.getNome(), p.getPreco(), p.getTipo(),
				p.getEstoquePronto(), p.getAntecedenciaDias(), p.getCategoria().getNome(),
				p.getIngredientes().stream().map(Ingrediente::getNome).sorted().toList());
	}
}
