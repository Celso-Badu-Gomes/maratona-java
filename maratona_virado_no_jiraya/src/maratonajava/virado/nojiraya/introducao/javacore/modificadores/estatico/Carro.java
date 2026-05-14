package maratonajava.virado.nojiraya.introducao.javacore.modificadores.estatico;

public class Carro {
	private String nome;
	private double velocidadeMaxima;
	private static double velocidadeLimite = 250;
	
	//construtor
	public Carro(String nome, double velocidadeMaxima) {
		this.nome = nome;
		this.velocidadeMaxima = velocidadeMaxima;
	}
	
	public void imprime() {
		System.out.println("----------------------");
		System.out.println("Nome: "+this.nome);
		System.out.println("Velocidade Maxima: "+this.velocidadeMaxima);
		System.out.println("Limite de Velocidade: "+Carro.velocidadeLimite);
		//classe estatica, deve ser acessado pela propria classe, "Carro".
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public double getVelocaidaMaxima() {
		return velocidadeMaxima;
	}
	public void setVelocaidaMaxima(double velocaidaMaxima) {
		this.velocidadeMaxima = velocaidaMaxima;
	}
	public static double getVelocidadeLimite() {
		return Carro.velocidadeLimite;
	}
	public static void setVelocidaLimite(double velocidadeLimite) {
		Carro.velocidadeLimite = velocidadeLimite;
	}
}
