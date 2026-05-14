package maratonajava.virado.nojiraya.introducao.javacore.metodos;

//Crie uma classe funcionarios com os seguintes atributos:
//nome, idade e salario (3 salarios devem ser guardados)

//dois metodos devem ser criados
//1 - imprimir os dados, tirar a media dos salarios e imprimir o resultados

public class Funcionarios{
	private String nome;
	private int idade;
	private double[] salarios;
	private double media;
	
	public void imprime() {
		System.out.println(this.nome);
		System.out.println(this.idade);
		for (double salario : salarios) {
			System.out.print(salario+ " ");
		}
		
		mediaSalario();
		
	}
	
	public void mediaSalario() {
		for (double salario : salarios) {
			media = media + salario;
		}
		media = media/salarios.length;
		
		System.out.println("\nMedia dos salarios: "+ media);
	}
	public void setNome(String nome) {
		this.nome = nome;
	}	
	public void setIdade(int idade) {
		this.idade = idade;
	}	
	public void setSalarios(double[] salarios) {
		this.salarios = salarios;
	}		
	public String getNome() {
		return nome;
	}
	public int getIdade() {
		return idade;
	}
	public double[] getSalarios() {
		return salarios;
	}
	public double getMedia() {
		return media;
	}
	
}


