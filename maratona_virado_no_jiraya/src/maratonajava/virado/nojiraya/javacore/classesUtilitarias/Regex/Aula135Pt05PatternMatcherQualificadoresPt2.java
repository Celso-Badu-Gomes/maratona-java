package maratonajava.virado.nojiraya.javacore.classesUtilitarias.Regex;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Aula135Pt05PatternMatcherQualificadoresPt2 {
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
		// . = 1.3 = 123, 133, 1@3, 1A3...

		String regex = "([a-zA-Z0-9\\._-])+@([a-zA-Z])+(\\.([a-zA-z])+)+";
		String texto = "badu@hotmail.com, 123badu@gmail.com, #@!zoro@mail.br, teste@gmail.com, sakura@mail, sakura@gmail.com.br";
		
		System.out.println("email valido");
		System.out.println("zoro@mail.br".matches(regex));
		//trazendo um arrye de toda a lista
		System.out.println(Arrays.toString(texto.split(",")));
		//removendo espaço
		System.out.println(texto.split(",")[0].trim());

		Pattern pattern = Pattern.compile(regex);
		Matcher matcher = pattern.matcher(texto);

		System.out.println("posicoes encontradas");

		while (matcher.find()) {
			System.out.print(matcher.start() + " " + matcher.group() + "\n");
		}

	}
}
