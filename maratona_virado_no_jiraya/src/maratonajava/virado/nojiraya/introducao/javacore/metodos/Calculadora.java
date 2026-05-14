package maratonajava.virado.nojiraya.introducao.javacore.metodos;

public class Calculadora {
	
	public void somaDoisNumeros() {
		//metodo SEM passagem de paramentro e SEM retorno
		System.out.println("Somando dois numeros...");
		System.out.println(10+10);
	}
	public void subtraiDoisNumeros() {
		System.out.println("Subtraindo dois numeros...");
		System.out.println(10-9);
	}
	
	public void multiplicaDoisNumeros(int num1, int num2) {
		//metodo COM passagem de paramentro e SEM retorno
		System.out.println(num1*num2);
	}
	
	public double divideDoisNumeros(double num1, double num2) {
		//metodo COM passagem de paramentro e COM retorno
		return num1/num2;
	}
	
	public void alteraDoisNumeros(int num1, int num2) {
		//parametros tipo primitivo
		num1 = 99;
		num2 = 85;
		
		System.out.println("Dentro do alteraDoisNumeros");
		System.out.println("num1"+num1);
		System.out.println("num2"+num2);
	}
	
	public void somaArrey(int [] number) {
		int soma = 0;
		
		for (int tempo : number) {
			soma = soma + tempo;
		}
		System.out.println(soma);
	}
	
	//outra forma: Varargs
	public void somaVarargs(int ...numeros ) {
		int soma = 0;
		
		for (int tempo : numeros) {
			soma = soma + tempo;
		}
		System.out.println(soma);
	}

}
