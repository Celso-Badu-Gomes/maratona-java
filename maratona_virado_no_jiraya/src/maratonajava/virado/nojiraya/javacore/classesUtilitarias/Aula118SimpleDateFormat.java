package maratonajava.virado.nojiraya.javacore.classesUtilitarias;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Aula118SimpleDateFormat {
	public static void main(String[] args) {
		//aqui da pra fazer muita costumização de datas.	
		//so seguir a documentacao->
		//https://docs.oracle.com/javase/8/docs/api/java/text/SimpleDateFormat.html
		String pattern = "yyyy.MM.dd G 'at' HH:mm:ss z";
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		
		System.out.println(sdf.format(new Date()));
		
	}
}
