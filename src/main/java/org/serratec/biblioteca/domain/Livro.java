package org.serratec.biblioteca.domain;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Livro{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Preencha o campo titulo.")
	@Size(max = 40)
	private String titulo;
	
	@NotNull(message = "Preencha o campo quantidade de páginas.")
	@Min(value = 1, message = "O livro deve ter pelo menos uma página.")
	private Integer qtdPaginas;
	
	@Embedded
	@Valid
	private Publicacao publicacao;

	public Livro(String titulo, Integer qtdPaginas,
			Publicacao publicacao) {
		this.titulo = titulo;
		this.qtdPaginas = qtdPaginas;
		this.publicacao = publicacao;
	}
	
	public Livro() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Integer getQtdPaginas() {
		return qtdPaginas;
	}

	public void setQtdPaginas(Integer qtdPaginas) {
		this.qtdPaginas = qtdPaginas;
	}

	public Publicacao getPublicacao() {
		return publicacao;
	}

	public void setPublicacao(Publicacao publicacao) {
		this.publicacao = publicacao;
	}
	
	
	
}
