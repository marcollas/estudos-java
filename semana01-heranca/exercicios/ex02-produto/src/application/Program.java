package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Produto;
import entities.ProdutoImportado;
import entities.ProdutoUsado;


public class Program {
	public static void main (String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		List<Produto> list = new ArrayList<>();
		
		System.out.print("Digite a quantidade de produtos: ");
		int n = sc.nextInt();
		
		for (int i=1; i<=n; i++) {
			System.out.print("O produto é Importado, Usado ou Normal (i,u,n)? ");
			char tipo = sc.next().charAt(0);
			System.out.print("Digite o nome do produto: ");
			sc.nextLine();
			String nome = sc.nextLine();
			System.out.print("Digite o preco do produto: ");
			Double price = sc.nextDouble();
			
			if (tipo == 'i') {
				System.out.print("Digite a taxa de alfandega: ");
				Double taxaAlfandega = sc.nextDouble();
				list.add(new ProdutoImportado(nome, price, taxaAlfandega));
			} else if (tipo == 'u') {
				System.out.print("Digite a data do produto (dd/MM/yyyy): ");
				String data = sc.next();
				LocalDate dataFabricacao = LocalDate.parse(data, fmt);
				list.add(new ProdutoUsado(nome, price, dataFabricacao));
			} else {
				list.add(new Produto(nome, price));
			}
		}
		
		System.out.println();
		System.out.println("PRODUTOS:");
		for (Produto produto: list) {
			System.out.println(produto.etiqueta());
		}
		
		sc.close();
	}

}
