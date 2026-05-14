package maratonajava.virado.nojiraya.introducao;

public class Aula26EstruturasCondicionaisPt07Switch {
	public static void main(String[] args) {
		//utilizando switch e dados os valores de 1 a 7, imprima se->
		//->o dia e util ou final de semana.
		//considere 1 para domingo.
		
		byte dia = 3;
		
		switch(dia) {
		case 1:
			System.out.println("domingo");
			break;
		case 2:
			System.out.println("segunda");
			break;
		case 3:
			System.out.println("terca");
			break;
		case 4:
			System.out.println("quarta");
			break;
		case 5:
			System.out.println("quinta");
			break;
		case 6:
			System.out.println("sexta");
			break;
		case 7:
			System.out.println("sabado");
			break;
		default:
			System.out.println("opção invalida! ");
		}
		
		if(dia < 1 || dia > 7) {
			System.out.println("Digite uma opcao valida!");
		}else if(dia == 1 || dia == 7) {
			System.out.println("final de semana");	
		}else {
			System.out.println("É dia util");
		}
		
	}
}
