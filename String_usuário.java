package String;

import java.util.Scanner;

public class String_usuário {

	public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
		
		String nome;
		String nome2;
		String mundo = "olá mundo!";
	
		System.out.println("Informe o nome 1:");
		nome = ler.next();
		
		System.out.println("Informe o nome 2:");
		nome2 = ler.next();
		
		
		if (nome.equals(nome2)) {
			int tamanho = nome.length();
			System.out.println("olá mundo!");
			System.out.println("tamanho da frase: " + tamanho);
		} else {
			System.out.println("a palavra não é igual ");

	       }
		}
}
