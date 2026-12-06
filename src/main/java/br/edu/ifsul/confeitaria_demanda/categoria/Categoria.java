package br.edu.ifsul.confeitaria_demanda.categoria;

import java.math.BigDecimal;

import jakarta.persistence.Column;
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
@Table(name = "categoria")
public class Categoria {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(length = 80, nullable = false, unique = true)
	private String nome;

	@Column(length = 200)
	private String descricao;

	@Column(name = "margem_lucro", precision = 5, scale = 2)
	private BigDecimal margemLucro;

	private boolean ativo;

	public Categoria(DadosCadastroCategoria dados) {
		this.ativo = true;
		this.nome = dados.nome();
		this.descricao = dados.descricao();
		this.margemLucro = dados.margemLucro();
	}

	public void atualiza(DadosAlteraCategoria dados) {
		if (dados.nome()!= null) {
			this.nome = dados.nome();
		}
		if (dados.descricao()!= null) {
			this.descricao = dados.descricao();
		}
		if (dados.margemLucro()!= null) {
			this.margemLucro = dados.margemLucro();
		}
	}

	public void remover() {
		this.ativo = false;
	}

}
