package maratonajava.virado.nojiraya.introducao;

public class Aula23EstruturasCondicionaisPt04TabelaVerdade {
	public static void main(String[] args) {
		//tabela verdade &&,II
		//V && V = Verdadeiro           V II V = Verdadeiro
		//V && F = Falso                V II F = Verdadeiro
		//F && V = Falso                F II V = Verdadeiro
		//F && F = Falso                F II F = Falso
		
		//ATIVIDADE
		
		//0 <= 34,712        9,70%
		//34,713 <= 68,507   37,35%
		//>68,508            49,50%
		
		
		double salarioAnual = 70000;
		double primeiraFaixa = 9.70 / 100;
		double segundaFaixa = 37.35 / 100;
		double terceiraFaixa = 49.50 / 100;
		double valorImposto;
		
		if(salarioAnual <= 34712) {
			valorImposto = salarioAnual * primeiraFaixa;
		}else if(salarioAnual >= 34713 && salarioAnual <= 68508) {
			valorImposto = salarioAnual * segundaFaixa;
		}else {
			valorImposto = salarioAnual * terceiraFaixa;
		}
		System.out.println(valorImposto);
		
	}

}
