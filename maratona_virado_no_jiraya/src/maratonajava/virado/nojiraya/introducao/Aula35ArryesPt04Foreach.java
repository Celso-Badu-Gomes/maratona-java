package maratonajava.virado.nojiraya.introducao;

public class Aula35ArryesPt04Foreach {
	public static void main(String[] args) {
		int numeros[] = new int[5];
		int [] numeros1 = {1,2,3,4,5};
		int [] numeros3 = new int[] {10,20,30,40,50};
		
		for(int i = 0; i<numeros.length; i++) {
			System.out.println(numeros1[i]);
		}
		//outra forma, porem nao podemos acessar o indice
		for(int num : numeros3) {
			System.out.println(num);
		}
		
	}

}
