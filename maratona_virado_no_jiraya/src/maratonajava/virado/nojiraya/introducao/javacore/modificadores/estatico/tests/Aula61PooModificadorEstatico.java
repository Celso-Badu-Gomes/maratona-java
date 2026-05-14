package maratonajava.virado.nojiraya.introducao.javacore.modificadores.estatico.tests;

import maratonajava.virado.nojiraya.introducao.javacore.modificadores.estatico.Carro;

public class Aula61PooModificadorEstatico {
	public static void main(String[] args) {
		Carro carro = new Carro("BMW", 280);
		Carro carro1 = new Carro("Mercedes", 189);
		Carro carro2 = new Carro("Audi", 290);
		
		Carro.setVelocidaLimite(180);
		//modificando a velocidade de todos os carros da classe "Carro".
		
		carro.imprime();
		carro1.imprime();
		carro2.imprime();
	}
}
