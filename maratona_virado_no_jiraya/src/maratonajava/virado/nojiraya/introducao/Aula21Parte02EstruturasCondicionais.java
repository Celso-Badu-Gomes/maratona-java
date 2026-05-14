package maratonajava.virado.nojiraya.introducao;

public class Aula21Parte02EstruturasCondicionais {
	public static void main(String[] args) {
		//age < 15 category children
		//age >=15 && age <18 category youth
		//age >= 18 category adult
		
		int age = 15;
		
		if(age < 15) {
			System.out.println("You are in the youth category children");
		}else if(age >= 15 && age < 18) {
			System.out.println("You are in the youth category youth");
		}else {
			System.out.println("You are in the youth category adult");
		}
	}
}
