package maratonajava.virado.nojiraya.javacore.String;

public class Aula108ClasseUtilitariaPt01String {
	public static void main(String[] args) {
		String nome = "Celso";
		String nome2 = "Celso";
		
		nome = nome.concat(" Badu");
		
		System.out.println(nome);
		
		System.out.println(nome == nome2);
		
		String nome3 = new String();
		System.out.println(nome2 == nome3);
		System.out.println(nome2 == nome3.intern());
	}
}
