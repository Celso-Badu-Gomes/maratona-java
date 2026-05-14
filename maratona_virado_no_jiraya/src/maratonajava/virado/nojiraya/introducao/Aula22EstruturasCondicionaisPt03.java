package maratonajava.virado.nojiraya.introducao;

public class Aula22EstruturasCondicionaisPt03 {
	public static void main(String[] args) {
		
		// doar se o salario for maior que 5000.
		double salario = 400;
		String msgDoar = "Vou doar 500 pro devdojo";
		String msgNaoDoar = "Ainda nao tenho condicoes, mas vou ter";
		String resultado;
		
		if (salario > 5000){
			resultado = msgDoar;
		}else {
			resultado = msgNaoDoar;
		}
		//System.out.println(resultado);
		
		//operador ternario
		//sintaxe do operador ternario:
		//String resultado = (condicao) ? verdadeiro : falso;
		
		resultado = salario > 500 ? msgDoar : msgNaoDoar;
		System.out.println(resultado);
	}
}
