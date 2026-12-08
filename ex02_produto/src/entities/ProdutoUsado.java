package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ProdutoUsado extends Produto{
	private LocalDate dataFabricacao;

	public ProdutoUsado() {
		super();
	}

	public ProdutoUsado(String name, Double preco, LocalDate dataFabricacao) {
		super(name, preco);
		this.dataFabricacao = dataFabricacao;
	}

	public LocalDate getDataFabricacao() {
		return dataFabricacao;
	}

	public void setDataFabricacao(LocalDate dataFabricacao) {
		this.dataFabricacao = dataFabricacao;
	}
	
	@Override
	public String etiqueta() {
	    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	    return super.etiqueta() 
	         + " (Data de fabricação: " 
	         + getDataFabricacao().format(fmt) 
	         + ")";
	}


}
