package entities;

import java.time.Year;

public class ItemAcervo {
	private String titulo;
	private String autor;
	private Year ano;
	
	public ItemAcervo() {
	}

	public ItemAcervo(String titulo, String autor, Year ano) {
		this.titulo = titulo;
		this.autor = autor;
		this.ano = ano;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public Year getAno() {
		return ano;
	}

	public void setAno(Year ano) {
		this.ano = ano;
	}
	
	public String descricao() {
		return String.format("%s, %s - %s", titulo, autor, ano);
	}
	
	public int prazoEmprestimo() {
		return 0;
	}

}
