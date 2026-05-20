package maratonajava.virado.nojiraya.javacore.classesUtilitarias.Regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Aula134Pt04PatternMatcherQualificadoresPt01 {
	public static void main(String[] args) {
		// meta caracteres
		// \d = todos os digitos
		// \D = tudo o que nao for digito
		// \s = tras todos os espaçoes em branco \t, \n, \f e \r
		// \S = tras todos os caracteres, excluindo os brancos
		// \w = a-ZA-Z, todos os digitos
		// \W = a-ZA-Z, o contrario do \w
		// []
		// ? = 0||1
		// * = 0 || +
		// + = 1 || +
		// {n/m} de n ate m
		// () = agrupamento
		// | = o(v|c)o ovo | oco
		// $ = fim da linha
		String regex = "0[xX]([0-9a-fA-F])+(\\s|$)";
		String texto = "12 0x 0x 0xFFABC 0x10G 0x1";

		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(texto);

		/*
		 * System.out.println("texto:  " + texto2);
		 * System.out.println("indice: 123456789 "); System.out.println("regex " +
		 * regex);
		 */
		System.out.println("posicoes encontradas");

		while (matcher.find()) {
			System.out.print(matcher.start() + " " + matcher.group() + "\n");
		}

		int numeroHexa = 0x59F86A;
		//System.out.println(numeroHexa);
	}
}
