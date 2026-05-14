package maratonajava.virado.nojiraya.classesabstratas.dominio;

public class Gerente extends Funcionario{
	public Gerente (String nome, double salario) {
		super(nome, salario);
	}
	@Override
	public void calculaBonus() {
		this.salario = this.salario + this.salario * 0.2;
	}
	
	@Override
	public String toString() {
		return "Gerente{" + 
				"Nome='" + nome + '\'' +
				", salario=" + salario +
				'}';
	}

}

