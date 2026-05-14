package maratonajava.virado.nojiraya.introducao;

public class Aula38ArryesMultidirecionaisPt03Inicializacao {
	public static void main(String[] args) {
		int [][] arreyInt = new int [3][];
		
		arreyInt[0] = new int[2];
		arreyInt[1] = new int[3];
		arreyInt[2] = new int[6];
		
		System.out.println("--------------------");
		for(int[] arrBase : arreyInt) {
			for(int num : arrBase) {
				System.out.println(num);
			}
			System.out.println("-----------------");
		}
	}

}
