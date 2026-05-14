package maratonajava.virado.nojiraya.introducao.javacore.heranca.sobrescrita.modificadorfinal.dominio.tests;

import maratonajava.virado.nojiraya.introducao.javacore.heranca.sobrescrita.modificadorfinal.dominio.Carro;
import maratonajava.virado.nojiraya.introducao.javacore.heranca.sobrescrita.modificadorfinal.dominio.Comprador;
import maratonajava.virado.nojiraya.introducao.javacore.heranca.sobrescrita.modificadorfinal.dominio.Ferrari;

public class Aula77ModificarFinalPt01 {
	public static void main(String[] args) {
		Carro carro = new Carro();
		Comprador comprador2 = new Comprador();
		
		System.out.println(Carro.VELOCIDADE_LIMITE);
		System.out.println(carro.COMPRADOR);
		
		carro.COMPRADOR.setNome("Celso");
		System.out.println(carro.COMPRADOR);
		
		Ferrari ferrari = new Ferrari();
		ferrari.setNome("Enzo");
		ferrari.imprime();
		
	
	}
}
