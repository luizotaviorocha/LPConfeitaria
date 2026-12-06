package br.edu.ifsul.confeitaria_demanda.categoria;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
	Page<Categoria> findAllByAtivoTrue(Pageable paginacao);
}
