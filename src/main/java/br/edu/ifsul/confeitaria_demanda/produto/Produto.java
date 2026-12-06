package br.edu.ifsul.confeitaria_demanda.produto;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import br.edu.ifsul.confeitaria_demanda.categoria.Categoria;
import br.edu.ifsul.confeitaria_demanda.ingrediente.Ingrediente;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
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
@Table(name = "produto")
public class Produto {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@ManyToOne
	@JoinColumn(name = "id_categoria", nullable = false)
	private Categoria categoria;
	
	@ManyToMany
	@JoinTable(name = "produto_ingrediente",
			joinColumns = @JoinColumn(name = "id_produto"),
			inverseJoinColumns = @JoinColumn(name = "id_ingrediente"))
	@ToString.Exclude
	private Set<Ingrediente> ingredientes = new HashSet<>();
	
	@Column(length = 120, nullable = false)
	private String nome;
	
	@Column(columnDefinition = "TEXT")
	private String descricao;
	
	@Column(precision = 9, scale = 2, nullable = false)
	private BigDecimal preco;
	
	@Enumerated(EnumType.STRING)
	@Column(length = 10, nullable = false)
	private TipoProduto tipo;
	
	@Column(name = "estoque_pronto")
	private Integer estoquePronto;
	
	private boolean ativo;
	
	@Column(name = "antecedencia_dias")
	private Integer antecedenciaDias;
	
	public Produto(DadosCadastroProduto dados, Categoria categoria, Set<Ingrediente> ingredientes) {
		this.ativo = true;
		this.categoria = categoria;
		this.ingredientes = ingredientes;
		this.nome = dados.nome();
		this.descricao = dados.descricao();
		this.preco = dados.preco();
		this.tipo = dados.tipo() != null ? dados.tipo() : TipoProduto.ENCOMENDA;
		this.estoquePronto = dados.estoquePronto() != null ? dados.estoquePronto() : 0;
		this.antecedenciaDias = dados.antecedenciaDias() != null ? dados.antecedenciaDias() : 1;
	}
	
	public void atualiza(DadosAlteraProduto dados, Categoria categoria, Set<Ingrediente> ingredientes) {
		if (categoria != null) {
			this.categoria = categoria;
		}
		if (ingredientes != null) {
			this.ingredientes.clear();
			this.ingredientes.addAll(ingredientes);
		}
		if (dados.nome()!= null) {
			this.nome = dados.nome();
		}
		if (dados.descricao()!= null) {
			this.descricao = dados.descricao();
		}
		if (dados.preco()!= null) {
			this.preco = dados.preco();
		}
		if (dados.tipo()!= null) {
			this.tipo = dados.tipo();
		}
		if (dados.estoquePronto()!= null) {
			this.estoquePronto = dados.estoquePronto();
		}
		if (dados.antecedenciaDias()!= null) {
			this.antecedenciaDias = dados.antecedenciaDias();
		}
	}
	
	public void remover() {
		this.ativo = false;
	}
	
}
