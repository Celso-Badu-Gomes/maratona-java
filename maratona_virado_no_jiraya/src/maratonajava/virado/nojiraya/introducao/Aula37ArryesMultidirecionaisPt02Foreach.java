package maratonajava.virado.nojiraya.introducao;

public class Aula37ArryesMultidirecionaisPt02Foreach {
	//usando a mesma logica da aula passada com foreach
	public static void main(String[] args) {
		int [][] dias = new int [3][3];
		
		dias[0][0] = 31;
		dias[0][1] = 28;
		dias[0][2] = 31;
		
		dias[1][0] = 31;
		dias[1][1] = 28;
		dias[1][2] = 30;
		
		dias[2][0] = 31;
		dias[2][1] = 28;
		dias[2][2] = 30;
		
		System.out.println("------------------------------------");
		for(int[] arrBase : dias) {
			for(int num : arrBase) {
				System.out.println(num);
			}
			System.out.println("---------------------------------");
		}
	}

}
