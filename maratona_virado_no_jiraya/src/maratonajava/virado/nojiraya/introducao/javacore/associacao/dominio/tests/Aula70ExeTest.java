package maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.tests;

import maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.Aluno;
import maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.Local;
import maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.Professor;
import maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio.Seminario;

public class Aula70ExeTest {
	public static void main(String[] args) {
		Local local = new Local("Rua badu 007");
		Aluno aluno = new Aluno("Celso", 12);
		Professor professor = new Professor("Gomes", "sexologista");
		Aluno[] alunosParaSeminario = {aluno};
		Seminario seminario = new Seminario("O q e sexo?", alunosParaSeminario, local);
		
		Seminario[] seminariosDisponiveis = {seminario};
		
		professor.setSeminarios(seminariosDisponiveis);
		
		professor.imprime();
	}
}
