package maratonajava.virado.nojiraya.introducao.javacore.introducaoclasses.test;

import maratonajava.virado.nojiraya.introducao.javacore.introducaoclasses.dominio.Carro;

public class Aula42PooAtv01 {
	public static void main(String[] args) {
		Carro carro = new Carro();
		Carro carro1 = new Carro();
		
		carro.nome = "Porche";
		carro.modelo =  "panamera";
		carro.ano = 1999;
		
		carro1.nome = "cadilac";
		carro1.modelo = "culiman";
		carro1.ano = 1553;
		
		//so se pode fazer isso com um mesmo tipo de objeto.
		carro1 = carro;
		
		System.out.println("Carro 1: ");
		System.out.printf("Voce comprou um carro por nome de %s, modelo %s, do ano de %d.",
				carro.nome, carro.modelo, carro.ano);
		
		System.out.println("\nCarro 2: ");
		System.out.printf("Voce comprou um carro por nome de %s, modelo %s, do ano de %d.",
				carro1.nome, carro1.modelo, carro1.ano);
	}

}
