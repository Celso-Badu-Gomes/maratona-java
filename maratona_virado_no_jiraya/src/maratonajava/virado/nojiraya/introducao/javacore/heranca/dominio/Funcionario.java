package maratonajava.virado.nojiraya.introducao.javacore.heranca.dominio;

public class Funcionario extends Pessoa{
	private double salario;
	
	static {
		System.out.println("Dentro do bloco de inicialização estatico de funcionario");
	}
	{
		System.out.println("dentro do bloco de inicialização nao estatico de funcionario 1");
	}
	{
		System.out.println("dentro do bloco de inicialização nao estatico de funcionario 2");
	}
	//contrutor
	public Funcionario(String nome) {
		super(nome);
		System.out.println("Dentro do contrutor de funcionario");
	}
	
	public void imprime() {
		super.imprime();//sobrepoe o metodo imprime da classe Pessoa 
		System.out.print(this.salario);
	}
	
	public void relatorioPagamento() {
		System.out.println();
		System.out.println("Eu, "+this.nome+", recebi o salario de: "+this.salario);
	}
	
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
}
