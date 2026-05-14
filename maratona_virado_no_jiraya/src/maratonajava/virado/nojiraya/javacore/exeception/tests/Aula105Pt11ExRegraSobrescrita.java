package maratonajava.virado.nojiraya.javacore.exeception.tests;


import maratonajava.virado.nojiraya.javacore.exeception.dominio.Funcionario;
import maratonajava.virado.nojiraya.javacore.exeception.dominio.LoginInvalidoException;
import maratonajava.virado.nojiraya.javacore.exeception.dominio.Pessoa;

public class Aula105Pt11ExRegraSobrescrita {
	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa();
		Funcionario funcionario = new Funcionario();
		
		try {
			funcionario.salvar();
		} catch (LoginInvalidoException e) {
			e.printStackTrace();
		}
		
	}
}
