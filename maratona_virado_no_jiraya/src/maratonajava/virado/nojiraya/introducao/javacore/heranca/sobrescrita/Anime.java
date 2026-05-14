package maratonajava.virado.nojiraya.introducao.javacore.heranca.sobrescrita;

public class Anime {
	private String nome;
	
	//sobrescrita do metodo toString
	@Override
	public String toString() {
		return "Anime: "+this.nome;
	}
	
	//construtor
	public Anime(String nome) {
		this.nome = nome;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
}
