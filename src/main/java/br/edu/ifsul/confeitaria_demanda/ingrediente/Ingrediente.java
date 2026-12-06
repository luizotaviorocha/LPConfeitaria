package br.edu.ifsul.confeitaria_demanda.ingrediente;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
@Table(name = "ingrediente")
public class Ingrediente {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nome;
	private String unidade;
	private Integer quantidade;
	private Double minimo;
	private Double custo;
	private LocalDate validade;
	private boolean ativo;
	
	public Ingrediente(DadosCadastroIngrediente dados) {
		this.ativo = true;
		this.nome = dados.nome();
		this.unidade = dados.unidade();
		this.quantidade = dados.quantidade() != null ? dados.quantidade() : 0;
		this.minimo = dados.minimo();
		this.custo = dados.custo();
		this.validade = dados.validade();
	}
	
	public void atualiza(DadosAlteraIngrediente dados) {
		if (dados.nome()!= null) {
			this.nome = dados.nome();
		}
		if (dados.unidade()!= null) {
			this.unidade = dados.unidade();
		}
		if (dados.quantidade()!= null) {
			this.quantidade = dados.quantidade();
		}
		if (dados.minimo()!= null) {
			this.minimo = dados.minimo();
		}
		if (dados.custo()!= null) {
			this.custo = dados.custo();
		}
		if (dados.validade()!= null) {
			this.validade = dados.validade();
		}
		
	}

	public void remover() {
		this.ativo = false;
	}
	
}
