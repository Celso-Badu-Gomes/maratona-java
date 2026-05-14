package maratonajava.virado.nojiraya.introducao.javacore.introducaoclasses.test;

import java.util.Scanner;

import maratonajava.virado.nojiraya.introducao.javacore.introducaoclasses.dominio.Carro;

public class Aula42PooAtv02 {
	public static void main(String[] args) {
		Carro carro = new Carro();
		Scanner leitor = new Scanner(System.in);
		
		
		System.out.print("Qual o nome de carro voce comprou? ");
		carro.nome = leitor.nextLine();
		
		System.out.print("Qual o modelo de carro voce comprou? ");
		carro.modelo = leitor.nextLine();
		
		System.out.print("Qual o ano do carro voce comprou? ");
		carro.ano = leitor.nextInt();
		
		System.out.printf("Nome: %s, modelo: %s e ano: %d",
				carro.nome, carro.modelo, carro.ano);
		leitor.close();
	}

}
