package maratonajava.virado.nojiraya.introducao;

public class Aula27EstruturasRepeticaoPt01 {
	public static void main(String[] args) {
		//estruturas de repeticao
		//while, do while e for
		
		int count = 0;
		
		while(count < 10) {
			count = count + 1;
			System.out.println(count);
		}
		count = 0;
		
		do {
			count = count + 1;
			System.out.println("repete pelo menos uma vez.");
		}while(count<10);
		
		for(int i = 0; i < 10; i++) {
			System.out.println("for");
		}
	}
}
