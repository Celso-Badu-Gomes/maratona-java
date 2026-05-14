package maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio;


public class Local {
	private String endereco;
	
	
	//construtor
	public Local(String endereco) {
		this.endereco = endereco;
	}
	
	//get e set
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
}
