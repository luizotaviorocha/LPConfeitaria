package br.edu.ifsul.confeitaria_demanda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

import br.edu.ifsul.confeitaria_demanda.ingrediente.DadosAlteraIngrediente;
import br.edu.ifsul.confeitaria_demanda.ingrediente.DadosCadastroIngrediente;
import br.edu.ifsul.confeitaria_demanda.ingrediente.DadosListagemIngrediente;
import br.edu.ifsul.confeitaria_demanda.ingrediente.Ingrediente;
import br.edu.ifsul.confeitaria_demanda.ingrediente.IngredienteRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("ingrediente")
public class IngredienteController {
	@Autowired
	private IngredienteRepository repository;

	@PostMapping
	@Transactional
	public void cadastrar(@RequestBody @Valid DadosCadastroIngrediente dados) {
		System.out.println(dados);
		Ingrediente i = new Ingrediente(dados);

		this.repository.save(i);
	}

	@GetMapping
	public Page<DadosListagemIngrediente> listar(Pageable paginacao) {
		return this.repository.findAllByAtivoTrue(paginacao).map(DadosListagemIngrediente::new);
	}

	@GetMapping("/{id}")
	public DadosListagemIngrediente detalhar(@PathVariable Integer id) {
		return new DadosListagemIngrediente(buscarAtivo(id));
	}

	@PutMapping
	@Transactional
	public void alterar(@RequestBody @Valid DadosAlteraIngrediente dados) {
		Ingrediente ing = buscarAtivo(dados.id());
		ing.atualiza(dados);
	}

	@DeleteMapping("/{id}")
	@Transactional
	public void remover(@PathVariable Integer id) {
		Ingrediente ing = buscarAtivo(id);
		ing.remover();
	}

	private Ingrediente buscarAtivo(Integer id) {
		return this.repository.findById(id)
				.filter(Ingrediente::isAtivo)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"ingrediente nao encontrado"));
	}
}
