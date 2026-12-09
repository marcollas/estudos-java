package entities;

import java.time.Year;

public class Ebook extends ItemAcervo{
	private String formato;

	public Ebook() {
		super();
	}

	public Ebook(String titulo, String autor, Year ano, String formato) {
		super(titulo, autor, ano);
		this.formato = formato;
	}

	public String getFormato() {
		return formato;
	}

	public void setFormato(String formato) {
		this.formato = formato;
	}
	
	@Override
	public String descricao() {
		return super.descricao() + ", formato: " + getFormato();
	}
	@Override
	public int prazoEmprestimo() {
		return 0;
	}

}
