package maratonajava.virado.nojiraya.introducao;

public class Aula010TiposPrimitivosPt01 {
	public static void main(String[] args) {
		//primitive types
		//int, double, float, char, byte, short, long e boolean
		
		int age = 22;
		long bigNumber = 1000000;
		double wageDouble = 2000; 
		float wageFloat = 2500;
		byte ageByte = 18;
		short ageShort = 18;
		boolean trueBoolean = true;
		boolean falseBoolean = false;
		char caracter = '\u0041';
		
		//(String) it´s not primitive, buf if you use it a lot
		String name = "Celso Badu Gomes...";
		
		System.out.println(age);
		System.out.println(bigNumber);
		System.out.println(wageDouble);
		System.out.println(wageFloat);
		System.out.println(ageByte);
		System.out.println(ageShort);
		System.out.println(trueBoolean);
		System.out.println(falseBoolean);
		System.out.println(caracter);
		System.out.println(name);
	}
	
}
