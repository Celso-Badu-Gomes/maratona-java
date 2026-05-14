package maratonajava.virado.nojiraya.classesabstratas.dominio.tests;

import maratonajava.virado.nojiraya.classesabstratas.dominio.Desenvolvedor;
import maratonajava.virado.nojiraya.classesabstratas.dominio.Gerente;

public class Aula84ClassesAbstratasPt01 {
	public static void main(String[] args) {
		Gerente gerente = new Gerente("Nami", 5000);
		Desenvolvedor desenvolvedor = new Desenvolvedor("Toya", 12000);
		System.out.println(gerente);
		System.out.println(desenvolvedor);
		
		gerente.imprime();
		desenvolvedor.imprime();

 	}
}
