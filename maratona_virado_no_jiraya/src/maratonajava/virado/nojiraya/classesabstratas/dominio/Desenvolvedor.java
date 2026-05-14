package maratonajava.virado.nojiraya.classesabstratas.dominio;

public class Desenvolvedor extends Funcionario{
	public Desenvolvedor(String nome, double salario) {
		super(nome, salario);
	}
	
	@Override
	public void calculaBonus() {
		this.salario = this.salario + this.salario * 0.05;
		
	}
	
	public String toString() {
		return "Desenvolvedor{" + "Nome='" + nome + '\'' + 
				", Salario=" + salario +'}';
	}
	
}

