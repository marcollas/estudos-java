package entities;

import java.time.Year;

public class Revista extends ItemAcervo{
	private Integer edicao;

	public Revista() {
		super();
	}

	public Revista(String titulo, String autor, Year ano, Integer edicao) {
		super(titulo, autor, ano);
		this.edicao = edicao;
	}

	public Integer getEdicao() {
		return edicao;
	}

	public void setEdicao(Integer edicao) {
		this.edicao = edicao;
	}
	
	@Override
	public String descricao() {
		return super.descricao() + ", Edição Nº" + getEdicao();
	}
	@Override
	public int prazoEmprestimo() {
		return 7;
	}
}
