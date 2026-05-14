package maratonajava.virado.nojiraya.javacore.Wrappers;

public class Aula106ClassesUtilitariasPt01 {
	public static void main(String[] args) {
		//variaveis tipos primitivos
		byte byteP = 1;
		short shortP = 1;
		int intP = 1; //outboxing
		long longP = 10L;
		float floatP = 10F;
		double doubleP = 100;
		char charP = 'w';
		boolean booleanP = false;
		
		//tranformando variaveis tipos primitivos em Wrappers
		Byte byteW = 127;
		Short shortW = 1;
		Integer intW = 1;
		Long longW = 10L;
		Float floatW = 10F;
		Double doubleW = 100D;
		Character charW = 'w';
		Boolean booleanW = false;
		
		int i = intW; //unboxing
		Integer intw2 = Integer.parseInt("1");
		boolean verdadeiro = Boolean.parseBoolean("True");
		System.out.println(verdadeiro);
		
		System.out.println(Character.isDigit('a'));
		System.out.println(Character.isDigit('9'));
		System.out.println(Character.isLetterOrDigit('a'));
		System.out.println(Character.isUpperCase('a'));
		System.out.println(Character.isUpperCase('A'));
		System.out.println(Character.isLowerCase('a'));
		
	}
}
