package application;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

import entities.Ebook;
import entities.ItemAcervo;
import entities.Livro;
import entities.Revista;

public class Program {
	public static void main(String[] args) {
		
		List<ItemAcervo> list = new ArrayList<>();
		list.add(new Livro("Dom Casmurro", "Machado de Assis", Year.of(1899), 256));
		list.add(new Livro("Crime e Castigo", "Fiódor Dostoiévski", Year.of(1866), 560));
		list.add(new Revista("Conecta+", "Léo Dias", Year.of(2026), 1));
		list.add(new Revista("Diário USP", "Professor Girafalles", Year.of(2026), 5));
		list.add(new Ebook("Biblioteca da Meia Noite", "Matt Haig", Year.of(2021), "Epub"));
		list.add(new Ebook("Nunca Minta", "Freida McFadden", Year.of(2025), "Epub"));

		for (ItemAcervo item : list) {
			System.out.println(item.descricao() + " | Prazo: " + item.prazoEmprestimo() + " dias");
		}
				
		
		
	}

}
