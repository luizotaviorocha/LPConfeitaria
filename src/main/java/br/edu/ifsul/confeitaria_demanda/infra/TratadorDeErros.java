package br.edu.ifsul.confeitaria_demanda.infra;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class TratadorDeErros {

	public record DadosErroValidacao(String campo, String mensagem) {
	}

	public record DadosErro(String mensagem) {
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<List<DadosErroValidacao>> tratarErroValidacao(MethodArgumentNotValidException ex) {
		List<DadosErroValidacao> erros = ex.getFieldErrors().stream()
				.map(e -> new DadosErroValidacao(e.getField(), e.getDefaultMessage()))
				.toList();
		return ResponseEntity.badRequest().body(erros);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<DadosErro> tratarJsonInvalido(HttpMessageNotReadableException ex) {
		return ResponseEntity.badRequest().body(new DadosErro(
				"corpo da requisicao invalido: confira o JSON, o tipo (ENCOMENDA ou PRONTA) e as datas (yyyy-MM-dd)"));
	}

	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<DadosErro> tratarStatus(ResponseStatusException ex) {
		return ResponseEntity.status(ex.getStatusCode()).body(new DadosErro(ex.getReason()));
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<DadosErro> tratarIntegridade(DataIntegrityViolationException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(new DadosErro(
				"registro duplicado ou em conflito com outro registro (ex.: ja existe uma categoria com esse nome)"));
	}
}
