package br.edu.ifsul.confeitaria_demanda.ingrediente;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Integer> {
	Page<Ingrediente> findAllByAtivoTrue(Pageable paginacao);
}
