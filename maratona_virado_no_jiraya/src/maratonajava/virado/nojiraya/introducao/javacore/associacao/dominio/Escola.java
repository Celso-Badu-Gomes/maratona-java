package maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio;

public class Escola {
	private String nome;
	private Professor[] professores;
	
	//construtor
	public Escola(String nome) {
		this.nome = nome;
	}
	//sobrecarga
	public Escola(String nome, Professor[] professores) {
		this.nome = nome;
		this.professores = professores;
	}
	//metdodo de imprimir
	public void imprime() {
		System.out.println(this.nome);
		if(professores == null) return;
			for (Professor professor : professores) {
			System.out.println(professor.getNome());
		}
	}
	
	//get e set
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public Professor[] getProfessors(){
		return professores;
	}
}
