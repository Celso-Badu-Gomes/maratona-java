package maratonajava.virado.nojiraya.javacore.exeception.tests;

public class Aula98ExcecoesPt04 {
	public static void main(String[] args) {
		try {
			divisao(1, 0);
		} catch (RuntimeException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		System.out.println("Codigo finalizado");
	}
	private static int divisao(int a, int b) {
		if(b == 0) {
			throw new IllegalArgumentException("Argumento ilegar, nao pode ser 0.");
		}
	
		return a/b;
	}
}
