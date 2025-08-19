package com.br.challenge.literalura.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "autores")
public class AutorInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private Integer anoNascimento;
	private Integer anoFalecimento;
	
	@ManyToMany(mappedBy = "autores")
	private List<Livro> livros;
	
	public AutorInfo() {
		this.livros = new ArrayList<>();
	};

	public AutorInfo(Long id, String nome, Integer anoNascimento, Integer anoFalecimento, Livro livro) {
		this.id = id;
		this.nome = nome;
		this.anoNascimento = anoNascimento;
		this.anoFalecimento = anoFalecimento;
		this.livros = new ArrayList<>();
	}

	public AutorInfo(String nome, Integer anoNascimento, Integer anoFalecimento, Livro livro) {
		super();
		this.nome = nome;
		this.anoNascimento = anoNascimento;
		this.anoFalecimento = anoFalecimento;
		this.livros = new ArrayList<>();
		if(livro != null) {
			this.livros.add(livro);
		}
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setName(String nome) {
		this.nome = nome;
	}

	public Integer getAnoNascimento() {
		return anoNascimento;
	}

	public void setAnoNascimento(Integer anoNascimento) {
		this.anoNascimento = anoNascimento;
	}

	public Integer getAnoFalecimento() {
		return anoFalecimento;
	}

	public void setAnoFalecimento(Integer anoFalecimento) {
		this.anoFalecimento = anoFalecimento;
	}

	public List<Livro> getLivros() {
		return livros;
	}

	public void setLivros(List<Livro> livros) {
		this.livros = livros;
	}

	@Override
	public String toString() {
		return "\nNome:" + nome + "\nAno Nascimento:" + anoNascimento + "\nAno Falecimento:" + anoFalecimento;
	}
	
	
	
	
}
