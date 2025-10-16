package org.serratec.biblioteca.domain;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Embeddable
public class Publicacao {

	@NotBlank(message = "Preencha o campo autor.")
	@Column(length = 25)
	@Size(max = 25)
	private String autor;
	
	@NotNull(message = "Preencha o campo da data de publicacao.")
	private LocalDate dataPublicacao;
	
	@NotBlank(message = "Preencha o campo da editora.")
	@Column(length = 40)
	private String editora;
	
	public Publicacao() {
	}
	
	public Publicacao(String autor, LocalDate dataPublicacao, String editora) {
		this.autor = autor;
		this.dataPublicacao = dataPublicacao;
		this.editora = editora;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public LocalDate getDataPublicacao() {
		return dataPublicacao;
	}

	public void setDataPublicacao(LocalDate dataPublicacao) {
		this.dataPublicacao = dataPublicacao;
	}

	public String getEditora() {
		return editora;
	}

	public void setEditora(String editora) {
		this.editora = editora;
	}
	
	
}
