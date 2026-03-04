package aulasString;

public class Atividade02 {

	public static void main(String[] args) {
		// Entrada
		String frase = "Pedro Pescava Peixes no Píer";

		// Processamento
		int inicio = frase.indexOf("Peixes"); // Descobre onde começa a palavra
		String palavra = frase.substring(inicio, inicio + 6); // Isola a palavra

		// Saída
		System.out.println("Palavra encontrada: " + palavra);
	}

}
