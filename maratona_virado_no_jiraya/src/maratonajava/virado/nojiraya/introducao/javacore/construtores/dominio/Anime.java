package maratonajava.virado.nojiraya.introducao.javacore.construtores.dominio;

public class Anime {
	private String nome;
	private String tipos;
	private int episodios;
	private String genero;
	private String estudio;
	
	//construtor
	public Anime(String nome, String tipos, int episodios, String genero) {
		//this();   so funciona com outro construtor vazio. 
		this.nome = nome;
		this.tipos = tipos;
		this.episodios = episodios;
		this.genero = genero;
	}
	// sobrecarga de contrutor
	public Anime(String nome, String tipos, int episodios, String genero, String estudio) {
		this(nome, tipos, episodios, genero);
		this.estudio = estudio;
	}
	
	//metodo de impressao
	public void imprime() {
		System.out.println(this.nome);
		System.out.println(this.tipos);
		System.out.println(this.episodios);
		System.out.println(this.genero);
		System.out.println(this.estudio);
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
