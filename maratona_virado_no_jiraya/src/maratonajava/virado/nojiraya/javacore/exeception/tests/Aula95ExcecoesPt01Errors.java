package maratonajava.virado.nojiraya.javacore.exeception.tests;

public class Aula95ExcecoesPt01Errors {
	public static void main(String[] args) {
		//aqui chama a funcao recursiva para forcar o erro de memoria
		recursividade();
	}
	public static void recursividade() {
		recursividade();
	}
}
