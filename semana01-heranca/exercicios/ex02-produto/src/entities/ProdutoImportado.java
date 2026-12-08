package entities;

public class ProdutoImportado extends Produto{
	private Double taxaAlfandega;

	public ProdutoImportado() {
		super();
	}

	public ProdutoImportado(String nome, Double preco, Double taxaAlfandega) {
		super(nome, preco);
		this.taxaAlfandega = taxaAlfandega;
	}

	public Double getTaxaAlfandega() {
		return taxaAlfandega;
	}

	public void setTaxaAlfandega(Double taxaAlfandega) {
		this.taxaAlfandega = taxaAlfandega;
	}
	
	public Double precoTotal() {
		return getPreco() + getTaxaAlfandega();
	}
	@Override
	public String etiqueta() {
		return String.format("%s - $%.2f (Taxa de alfândega: $%.2f)", getNome(), precoTotal(), taxaAlfandega);
	}
}
