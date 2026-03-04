package String;

import java.util.Scanner;

public class String_exercicio {

	public static void main(String[] args) {
		String name = "tedro tescava teixes no tier";
		String corrigir = name.replace("t", "p");
		String corrigido = "pedro pescava peixes no pier";
		String peixes = corrigido.substring(14, 20);
		String x = corrigido.substring(17, 18);
		
		Scanner ler = new Scanner(System.in);
		
		String nome;
		String nome2;
		String mundo = "olá mundo!";
	
		System.out.println("Informe o nome 1:");
		nome = ler.next();
		
		System.out.println("Informe o nome 2:");
		nome2 = ler.next();
		
		
		if (nome.equals(nome2)) {
			System.out.println("olá mundo!");
			int tamanho = mundo.length();
			System.out.println("tamanho da frase: " + tamanho);
				
		
		System.out.println("Antes:" + name + "Depois:" + corrigir);
		System.out.println("Pedro pescava peixes no pier: " + peixes);
		System.out.println("letra:" + x);
		
     	}
		
	}
		
}
