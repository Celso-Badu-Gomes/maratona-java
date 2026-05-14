package maratonajava.virado.nojiraya.introducao.javacore.blocoInicializacao;

public class Anime {
	private String nome;
	private int[] episodios;
	//bloco de inicialização
	{
		//System.out.println("dentro do bloco de inicialização");
		episodios = new int[50];
		for (int i = 0; i < episodios.length; i++) {
			episodios[i] = i+1;
		}
	}
	//construtor s/argumentos
	public Anime(String nome) {
		this.nome = nome;
	}
	//construtor c/argumentos
	public Anime() {
		
		for (int episodio : this.episodios) {
			System.out.print(episodio + " ");
		}
		System.out.println();
	}	
	//get
	public String getNome() {
		return nome;
	}
	public int[] getEpisodios() {
		return episodios;
	}
}
