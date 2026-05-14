package maratonajava.virado.nojiraya.javacore.String;

public class Aula111ClassesUtilitariasPt04StringBuilder {
	public static void main(String[] args) {
		String nome = "Celso Gomes";
		nome.concat("DevDojo");
		System.out.println(nome);
		
		StringBuilder sb = new StringBuilder("Celso Gomes");
		sb.append(" Dev Dojo ").append("Gostoso");
		sb.reverse();
		//sb.reverse();
		sb.delete(0, 3);
		System.out.println(sb);
	}
}
