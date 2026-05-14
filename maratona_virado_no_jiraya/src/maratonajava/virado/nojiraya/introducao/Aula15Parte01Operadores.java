package maratonajava.virado.nojiraya.introducao;
/**
 * nessa aula tratamos dos operadores aritmeticos
 * in this lesson we discuss arithmetic operators 
 */
public class Aula15Parte01Operadores {
	public static void main(String[] args) {
		// + - * /
		int numero01 = 10;
		int numero02 = 15;
		
		System.out.println(numero01+numero02);
		
		// %
		int rest = 20 % 8;
		System.out.println(rest);
		
		// < > <= => == !=
		boolean isDezMaiorQueVinte = 10 > 20;
		boolean isDezMenorQueVinte = 10 < 20;
		boolean isDezIgualVinte = 10 == 11;
		boolean isDezDiferenteVinte = 10 != 11;
		
		System.out.println(isDezMaiorQueVinte);
		System.out.println(isDezMenorQueVinte);
		System.out.println(isDezIgualVinte);
		System.out.println(isDezDiferenteVinte);
		
		// && (and) || (or) ! (not) 
		int idade = 29;
		float salario = 3500F;
		boolean isDentroDaLeiMaiorQueTrinta = idade >= 30 && salario >= 4612;
		boolean isDentroDaLeiMenorQueTrinta = idade < 30 && salario >= 3381;
		
		System.out.println(isDentroDaLeiMaiorQueTrinta);
		System.out.println(isDentroDaLeiMenorQueTrinta);
		
		double valorTotalContaCorrente = 200;
		double valorTotalContaPoupanca = 10000;
		float valorPlayStation = 5000;
		boolean playstationCincoCompravel = valorTotalContaCorrente > valorPlayStation || 
				valorTotalContaPoupanca > valorPlayStation;
		
		System.out.println(playstationCincoCompravel);
		
		//assignment operators
		//= += -= *= /= %=
		
		double bonus = 1800;
		//bonus = bonus + 1000;
		//in addition to do 
		bonus += 1000; //just change the signal 
		
		System.out.println(bonus);
	}

}
