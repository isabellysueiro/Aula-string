package aulasString;

public class CorrigeFrases {

	public static void main(String[] args) {
		// Frase errada
		String fraseErrada = "Tedro Tescava Teixes no Tíer";

		// Correção
		String fraseCorreta = fraseErrada.replaceAll("T", "P");

		// Resultado
		System.out.println("Antes: " + fraseErrada);
		System.out.println("Depois: " + fraseCorreta);

	}

}
