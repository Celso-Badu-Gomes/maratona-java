package maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio;

import java.util.Scanner;

public class LeituraTecladoPt01Aula68 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Digite seu nome: ");
		String nome = entrada.nextLine();
		System.out.print("Digite sua idade: ");
		int idade = entrada.nextInt();
		System.out.print("Dite M ou F para seu sexo: ");
		char sexo = entrada.next().charAt(0);//pega a primeira posicacao da palavara
		
		System.out.println("------------------------");
		System.out.println("Nome: "+nome);
		System.out.println("Idade: "+idade);
		System.out.println("Sexo: "+sexo);
		
		entrada.close();
	}
}
