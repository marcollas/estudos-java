package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Funcionario;
import entities.FuncionarioTerceirizado;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<Funcionario> list = new ArrayList<>();
		
		System.out.print("Entre com a quantidade de funcionarios: ");
		int n = sc.nextInt();
		
		
		for (int i=1; i<=n; i++) {
			System.out.println();
			System.out.print("Ele é um Funcionário ou Terceirizado(f/t)? ");
			char ch = sc.next().charAt(0);
			System.out.print("Digite o nome do Funcionario/Terceirizado: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.print("Digite a quantidade de horas trabalhadas: ");
			int horas = sc.nextInt();
			System.out.print("Digite o valor recebido por horas: ");
			double valorPorHoras = sc.nextDouble();
		
			if(ch == 'f') {
				list.add(new Funcionario(name, horas, valorPorHoras));
			} else {
				System.out.print("Digite as despesas do Terceirizado: ");
				double despesaAdicional = sc.nextDouble();
				list.add(new FuncionarioTerceirizado(name, horas, valorPorHoras, despesaAdicional));
			}
		}
		
		System.out.println("");
		System.out.println("PAGAMENTOS:");
		for (Funcionario func : list) {
			double pagamento = func.pagamento();
			if (func instanceof FuncionarioTerceirizado) {
			    System.out.println("Terceirizado " + func.getName() + " $" + String.format("%.2f", pagamento));
			} else {
				System.out.println("Funcionario " + func.getName() + " $" + String.format("%.2f", pagamento));

			}
		}
		
		sc.close();
	}

}
