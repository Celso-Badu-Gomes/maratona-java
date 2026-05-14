package maratonajava.virado.nojiraya.introducao.javacore.introducaoclasses.test;

import maratonajava.virado.nojiraya.introducao.javacore.introducaoclasses.dominio.Professor;

public class ProfessorTest01 {
	public static void main(String[] args) {
		Professor  professor = new  Professor();
		
		professor.nome = "Naruto";
		professor.idade = 10;
		professor.sexo = 'M';
		
		System.out.printf("O nome do professor é %s, com idade de %d, do sexo %c.", professor.nome,
				professor.idade, professor.sexo);
	}
}
