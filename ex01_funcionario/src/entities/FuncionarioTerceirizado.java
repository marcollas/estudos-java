package entities;

public class FuncionarioTerceirizado extends Funcionario{
	private Double despesaAdicional;

	public FuncionarioTerceirizado() {
		super();
	}

	public FuncionarioTerceirizado(String name, Integer horas, Double valorPorHora, Double despesaAdicional) {
		super(name, horas, valorPorHora);
		this.despesaAdicional = despesaAdicional;
	}

	public Double getDespesaAdicional() {
		return despesaAdicional;
	}

	public void setDespesaAdicional(Double despesaAdicional) {
		this.despesaAdicional = despesaAdicional;
	}
	
	@Override
	public double pagamento() {
		return getHoras() * getValorPorHora() + (despesaAdicional * 1.10);
	}
	

}
