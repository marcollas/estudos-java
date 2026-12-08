package entities;

public class ProdutoImportado extends Produto{
	private Double taxaAlfandega;

	public ProdutoImportado() {
		super();
	}

	public ProdutoImportado(String name, Double preco, Double taxaAlfandega) {
		super(name, preco);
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
		return String.format(getName() + " - $%.2f", precoTotal());
	}
}
