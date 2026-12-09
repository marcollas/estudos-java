package entities;

import java.time.Year;

public class Livro extends ItemAcervo{
	private Integer paginas;

	public Livro() {
		super();
	}

	public Livro(String titulo, String autor, Year ano, Integer paginas) {
		super(titulo, autor, ano);
		this.paginas = paginas;
	}

	public Integer getPaginas() {
		return paginas;
	}

	public void setPaginas(Integer paginas) {
		this.paginas = paginas;
	}
	
	@Override
	public String descricao() {
		return super.descricao() + ", Páginas: " + getPaginas();
	}
	
	@Override
	public int prazoEmprestimo() {
		return 14;
	}
}
