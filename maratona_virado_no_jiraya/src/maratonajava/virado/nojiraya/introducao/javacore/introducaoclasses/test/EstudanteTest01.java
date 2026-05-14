package maratonajava.virado.nojiraya.introducao.javacore.introducaoclasses.test;

import maratonajava.virado.nojiraya.introducao.javacore.introducaoclasses.dominio.Estudante;

public class EstudanteTest01 {
	public static void main(String[] args) {
		Estudante estudante = new Estudante();
		
		estudante.nome = "Badu Gomes";
		estudante.idade = 35;
		estudante.sexo = 'M';
		
		System.out.println(estudante.nome);
		System.out.println(estudante.idade);
		System.out.println(estudante.sexo);
		
	}

}
