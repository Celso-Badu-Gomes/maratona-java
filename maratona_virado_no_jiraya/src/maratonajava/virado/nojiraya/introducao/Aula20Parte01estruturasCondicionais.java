package maratonajava.virado.nojiraya.introducao;

public class Aula20Parte01estruturasCondicionais {
	public static void main(String[] args) {
		
		int idade = 17;
		boolean  isAutorizaoSimNao = idade >= 18;
		
		if (idade >= 18) {
			System.out.println("Autorizado a comprar pinga. ");
		}
		if (isAutorizaoSimNao) {
			System.out.println("Autorizado a comprar cachaça");
		}
		// using to !
		if(!isAutorizaoSimNao) {
			System.out.println("Nao autorizado a comprar cachaça");
		}
	}

}
