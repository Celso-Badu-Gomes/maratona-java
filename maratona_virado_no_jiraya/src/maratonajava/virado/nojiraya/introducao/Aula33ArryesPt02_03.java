package maratonajava.virado.nojiraya.introducao;

public class Aula33ArryesPt02_03 {
	//byte, short, int, long, float, e double valor padrao e 0
	//char valor padrao e '\0000' ''
	//boolean e false e
	//String e null
	public static void main(String[] args) {
		
		String [] nomes = new String[4];
		
		nomes [0] = "Naruto";
		nomes [1] = "Goku";
		nomes [2] = "Mia Kalifa";
		nomes [3] = "Madara";
		
		for(int i = 0; i<nomes.length; i++) {
			System.out.println(nomes[i]);
		}
	}

}
