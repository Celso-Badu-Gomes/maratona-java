package maratonajava.virado.nojiraya.introducao.javacore.metodos.test;

import maratonajava.virado.nojiraya.introducao.javacore.metodos.Funcionarios;

public class Aula53Pt10MetodosExe {
	public static void main(String[] args) {
		Funcionarios funcionarios = new Funcionarios();
		
		funcionarios.setNome("Celso");
		funcionarios.setIdade(18); 
		funcionarios.setSalarios(new double[]{1621.20,1321.10,5823.89});
		
		funcionarios.imprime();
	}
}
