package br.edu.ifsul.confeitaria_demanda.categoria;

import java.math.BigDecimal;

public record DadosListagemCategoria(Integer id, String nome, String descricao, BigDecimal margemLucro) {
	public DadosListagemCategoria(Categoria c) {
		this(c.getId(), c.getNome(), c.getDescricao(), c.getMargemLucro());
	}
}
