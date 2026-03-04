package String;

public class String_exercicio {

	public static void main(String[] args) {
		String name = "tedro tescava teixes no tier";
		String corrigir = name.replace("t", "p");
		String corrigido = "pedro pescava peixes no pier";
		String peixes = corrigido.substring(14, 20);
		String x = corrigido.substring(17, 18);
		String usuario = "Lucas";
		String usuario2 = "Lucas";
		String mundo = "olá mundo!";
		
		if (usuario.equals(usuario2)) {
			System.out.println("olá mundo!");
			int tamanho = mundo.length();
			System.out.println("tamanho da frase: " + tamanho);
				
		
		System.out.println("Antes:" + name + "Depois:" + corrigir);
		System.out.println("Pedro pescava peixes no pier: " + peixes);
		System.out.println("letra:" + x);
		
     	}
		
	}
		
}
