package br.edu.ifsul.confeitaria_demanda.controller;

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
import br.edu.ifsul.confeitaria_demanda.categoria.DadosAlteraCategoria;
import br.edu.ifsul.confeitaria_demanda.categoria.DadosCadastroCategoria;
import br.edu.ifsul.confeitaria_demanda.categoria.DadosListagemCategoria;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("categoria")
public class CategoriaController {
	@Autowired
	private CategoriaRepository repository;

	@PostMapping
	@Transactional
	public void cadastrar(@RequestBody @Valid DadosCadastroCategoria dados) {
		System.out.println(dados);
		Categoria c = new Categoria(dados);

		this.repository.save(c);
	}

	@GetMapping
	public Page<DadosListagemCategoria> listar(@PageableDefault(sort = "nome") Pageable paginacao) {
		return this.repository.findAllByAtivoTrue(paginacao).map(DadosListagemCategoria::new);
	}

	@GetMapping("/{id}")
	public DadosListagemCategoria detalhar(@PathVariable Integer id) {
		return new DadosListagemCategoria(buscarAtiva(id));
	}

	@PutMapping
	@Transactional
	public void alterar(@RequestBody @Valid DadosAlteraCategoria dados) {
		Categoria cat = buscarAtiva(dados.id());
		cat.atualiza(dados);
	}

	@DeleteMapping("/{id}")
	@Transactional
	public void remover(@PathVariable Integer id) {
		Categoria cat = buscarAtiva(id);
		cat.remover();
	}

	private Categoria buscarAtiva(Integer id) {
		return this.repository.findById(id)
				.filter(Categoria::isAtivo)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"categoria nao encontrada"));
	}
}
