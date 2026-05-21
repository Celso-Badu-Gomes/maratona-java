package maratonajava.virado.nojiraya.javacore.classesUtilitarias.Regex;

public class Aula137Pt01TokenDelimitador {
	public static void main(String[] args) {
		String texto = "Celso, Badu, Gomes, true, 200";
		String[] nomes = texto.split(", ");
		
		for(String nome: nomes) {
			System.out.println(nome);
		}
		
	}
}
