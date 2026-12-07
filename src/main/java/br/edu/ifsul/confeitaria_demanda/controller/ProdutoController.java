package br.edu.ifsul.confeitaria_demanda.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.edu.ifsul.confeitaria_demanda.categoria.Categoria;
import br.edu.ifsul.confeitaria_demanda.categoria.CategoriaRepository;
import br.edu.ifsul.confeitaria_demanda.ingrediente.Ingrediente;
import br.edu.ifsul.confeitaria_demanda.ingrediente.IngredienteRepository;
import br.edu.ifsul.confeitaria_demanda.produto.DadosAlteraProduto;
import br.edu.ifsul.confeitaria_demanda.produto.DadosCadastroProduto;
import br.edu.ifsul.confeitaria_demanda.produto.DadosListagemProduto;
import br.edu.ifsul.confeitaria_demanda.produto.Produto;
import br.edu.ifsul.confeitaria_demanda.produto.ProdutoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("produto")
public class ProdutoController {
	@Autowired
	private ProdutoRepository repository;
	
	@Autowired
	private CategoriaRepository categoriaRepository;
	
	@Autowired
	private IngredienteRepository ingredienteRepository;
	
	@PostMapping
	@Transactional
	public void cadastrar(@RequestBody @Valid DadosCadastroProduto dados) {
		System.out.println(dados);
		Categoria categoria = buscarCategoria(dados.categoriaId());
		Set<Ingrediente> ingredientes = buscarIngredientes(dados.ingredientesIds());
		Produto p = new Produto(dados, categoria, ingredientes);
		
		this.repository.save(p);
	}
	
	@GetMapping
	@Transactional
	public Page<DadosListagemProduto> listar(@PageableDefault(sort = "nome") Pageable paginacao) {
		return this.repository.findAllByAtivoTrue(paginacao).map(DadosListagemProduto::new);
	}
	
	@GetMapping("/{id}")
	@Transactional
	public DadosListagemProduto detalhar(@PathVariable Integer id) {
		return new DadosListagemProduto(buscarAtivo(id));
	}

	@PutMapping
	@Transactional
	public void alterar(@RequestBody @Valid DadosAlteraProduto dados) {
		Produto prod = buscarAtivo(dados.id());
		
		Categoria categoria = null;
		if (dados.categoriaId() != null) {
			categoria = buscarCategoria(dados.categoriaId());
		}
		Set<Ingrediente> ingredientes = null;
		if (dados.ingredientesIds() != null) {
			ingredientes = buscarIngredientes(dados.ingredientesIds());
		}
		
		prod.atualiza(dados, categoria, ingredientes);
	}
	
	@DeleteMapping("/{id}")
	@Transactional
	public void remover(@PathVariable Integer id) {
		Produto prod = buscarAtivo(id);
		prod.remover();
	}

	private Produto buscarAtivo(Integer id) {
		return this.repository.findById(id)
				.filter(Produto::isAtivo)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"produto nao encontrado"));
	}

	private Categoria buscarCategoria(Integer id) {
		return this.categoriaRepository.findById(id)
				.filter(Categoria::isAtivo)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
						"categoria inexistente ou inativa"));
	}
	
	private Set<Ingrediente> buscarIngredientes(Set<Integer> ids) {
		if (ids.stream().anyMatch(Objects::isNull)) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"id de ingrediente invalido");
		}
		List<Ingrediente> encontrados = this.ingredienteRepository.findAllById(ids);
		if (encontrados.size() != ids.size() || !encontrados.stream().allMatch(Ingrediente::isAtivo)) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"ingrediente inexistente ou inativo");
		}
		return new HashSet<>(encontrados);
	}
}
