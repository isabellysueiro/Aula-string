package aulasString;

import java.util.Scanner;

public class Atividade04 {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		String frase;
		
		
		System.out.println("Informe a sua frase");
		frase = ler.nextLine();
		
		System.out.println("Qual caracter você quer?");
		 int posicao = ler.nextInt();
		
			int letras = frase.length();
			char letra = frase.charAt(posicao);
		
		System.out.println("O caracter é  " + letra );
		System.out.println("A frase tem: " + letras + " letras.");
		System.out.println(frase);
		
		if (frase.equals("Olá mundo")) {
			System.out.println("A sua palavra é Olá mundo");}


	}

}
