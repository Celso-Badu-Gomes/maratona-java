package maratonajava.virado.nojiraya.javacore.exeception.tests;

public class Aula100ExcecoesPt06BlocoFinaly {
	public static void main(String[] args) {
		abreConexao();
	}
	private static String abreConexao() {
		try {
			System.out.println("Abrindo arquivo");
			System.out.println("Escrevendo dados no arquivo");
			return "conexao aberta";
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("Fechando o recurso liberado pelo SO");
		}
		return null;
	}
}
