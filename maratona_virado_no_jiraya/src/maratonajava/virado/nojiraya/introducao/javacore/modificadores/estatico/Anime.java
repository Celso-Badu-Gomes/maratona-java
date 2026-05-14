package maratonajava.virado.nojiraya.introducao.javacore.modificadores.estatico;

public class Anime {
	private String nome;
	private static int[] episodios;
		
	//metodo de inicialização statico
	static {
		System.out.println("Dentro do bloco de inicialização");
		episodios = new int[40];
		for(int i = 0; i< episodios.length; i++) {
			episodios[i] = i+1;
		}
	}
	public Anime(String nome) {this.nome = nome; }
	
	public Anime() {
		for (int i : Anime.episodios) {
			System.out.println("episodio "+i);
		}
		System.out.println();
	}
	public String getNome() {return nome;}	
	public int[] getEpisodios() {return episodios;}
	
}


