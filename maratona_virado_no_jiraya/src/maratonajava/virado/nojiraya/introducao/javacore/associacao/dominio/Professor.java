package maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio;

public class Professor {
	private String nome;
	private String especialidade;
	private Seminario[] seminarios;
	
	//construtores 01
	public Professor(String nome) {
		this.nome = nome;
	}
	//sobrecarga do construtor anterior 02
	public Professor(String nome, String especialidade) {
		this.nome = nome;
		this.especialidade = especialidade;
	}
	//02
	public Professor(String nome, String especialidade, Seminario[] seminarios) {
		this.nome = nome;
		this.especialidade = especialidade;
		this.seminarios = seminarios;
	}
	
	//Metodo de Impressao
	public void imprime() {
		System.out.println("----------------");
		System.out.println("Professor: "+this.nome);
		if(this.seminarios == null) return;
		System.out.println("##Seminarios cadastrados##");
		
		for(Seminario seminario : this.seminarios) {
			System.out.println(seminario.getTitulo());
			System.out.println("Endereço: "+seminario.getLocal().getEndereco());
			if(seminario.getAlunos() == null || seminario.getAlunos().length == 0) continue;
			System.out.println("**Alunos**");
			for (Aluno aluno : seminario.getAlunos()) {
				System.out.println("Aluno: "+aluno.getNome()+"\nIdade: " +aluno.getIdade());
			}
		}
	}
	
    //get e set
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEspecialidade() {
		return especialidade;
	}
	public void setEspecialidade(String especialidade) {
		this.especialidade = especialidade;
	}
	public Seminario[] getSeminarios() {
		return seminarios;
	}
	public void setSeminarios(Seminario[] seminarios) {
		this.seminarios = seminarios;
	}

}
