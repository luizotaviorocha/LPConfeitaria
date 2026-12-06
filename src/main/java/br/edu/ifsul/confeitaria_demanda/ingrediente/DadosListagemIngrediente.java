package br.edu.ifsul.confeitaria_demanda.ingrediente;

public record DadosListagemIngrediente(Integer id, String nome, String unidade, Double custo, Integer quantidade) {
	public DadosListagemIngrediente(Ingrediente i) {
		this(i.getId(), i.getNome(), i.getUnidade(), i.getCusto(), i.getQuantidade());
	}
}
