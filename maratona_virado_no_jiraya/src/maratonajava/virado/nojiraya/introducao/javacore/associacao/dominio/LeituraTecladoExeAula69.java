package maratonajava.virado.nojiraya.introducao.javacore.associacao.dominio;

import java.util.Scanner;

public class LeituraTecladoExeAula69 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("O grande software de previsao do futuro");
		System.out.print("Digite uma pergunta e responderei Sim ou Nao: ");
		String pergunta = s.nextLine();
		
		if (pergunta.charAt(0) == ' ') {
			System.out.println("SIM");
		}else {
			System.out.println("NAO");
		}
		s.close();
	}
}
