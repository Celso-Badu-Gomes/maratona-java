package maratonajava.virado.nojiraya.introducao;

/*<portugues>
 * pratica
 * 
 * crie variaveis para os campos descritos abaixo entre <> e imprima
 * a seguinte mensagem: 
 * eu <nome> morando no <endereco>, confirmo que recebi oo salario de
 * <salario> a data <data>.
 * 
 * <english>
 * create variable for the fields described below between <> end print 
 * the following message:
 * I, <name>, living at <address>, confirm that i received the salary of <salary> 
 * on the date <date>.
 */
public class Aula03TiposPrimitivosExercicio {
	
	public static void main(String[] args) {
		String nome = "Celso";
		String endereco = "Av badu, na rua 2";
		double salario = 998.45;
		String dataRecebimentoSalario = "32/13/1999";
		String relatorio = "Eu, "+nome+", morando no endereco "+endereco+", confirmo que "
				+" recebi o salario de: "+salario+", na data de "+dataRecebimentoSalario+". ";
				
		System.out.println(relatorio);
		
	}


}
