package maratonajava.virado.nojiraya.introducao.javacore.sobrecargaMetodos.dominio;

public class Anime {
	private String nome;
	private String tipos;
	private int episodios;
	private String genero;
	
	//metodo de inicialização
	public void init(String nome, String tipos, int episodios) {
		this.tipos = tipos;
		this.nome = nome;
		this.episodios = episodios;
	}
	//sobrecarga de metodos, mesmo metodo, mas com parametris adicionaes
	public void init(String nome, String tipos, int episodios, String genero) {
		this.init(nome, tipos, episodios);
		this.genero = genero;
	}
	//metodo de impressao
	public void imprime() {
		System.out.println(this.tipos);
		System.out.println(this.nome);
		System.out.println(this.episodios);
		System.out.println(this.genero);
	}
	
	public void setTipos(String tipos) {
		this.tipos = tipos;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String nome() {
		return this.nome;
	}
	public String getTipos() {
		return this.tipos;
	}
	public void setEpisodios(int episodios) {
		this.episodios = episodios;
	}
	public int getEpisodios() {
		return this.episodios;
	}
	public void setGenero(String genero) {
		this.genero = genero;
	}
	public String getGenero() {
		return this.genero;
	}
}
