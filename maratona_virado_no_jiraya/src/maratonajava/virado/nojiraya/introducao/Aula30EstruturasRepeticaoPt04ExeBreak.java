package maratonajava.virado.nojiraya.introducao;

public class Aula30EstruturasRepeticaoPt04ExeBreak {
	//dado um valor de um carro, descubra em quantas vezes ele pode ser parcelado
	//condicao valorParcela >= 1000
	public static void main(String[] args) {
		double valorCarro = 30000;
		
		for(int parcela = 1; parcela <= valorCarro; parcela++) {
			double valorParcela = valorCarro/parcela;
			
			if(valorParcela < 1000) {
				break;
			}
			System.out.printf("Parcela %d: R$: %.2f\n", parcela, valorParcela);
			
		}
	}

}
