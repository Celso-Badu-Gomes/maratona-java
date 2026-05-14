package maratonajava.virado.nojiraya.javacore.String;

public class Aula110ClassesutilitariasPt03DesemStrings {
	public static void main(String[] args) {
		//conctString
		long inicio = System.currentTimeMillis();
		concatString(1_000_000);
		long fim = System.currentTimeMillis();
		System.out.println("Tempo gasto para a String " + (fim - inicio) + "ms");
		
		//concatStringBuilder
		long inicio2 = System.currentTimeMillis();
		concatStringBuilder(1_000_000);
		long fim2 = System.currentTimeMillis();
		System.out.println("Tempo gasto para a StringBuilder " + (fim2 - inicio2) + "ms");
		
		//concatStringBuffer
		long inicio3 = System.currentTimeMillis();
		concatStringBuffer(1_000_000);
		long fim3 = System.currentTimeMillis();
		System.out.println("Tempo gasto para a StringBuffer " + (fim3 - inicio3) + "ms");
		
	}
	private static void concatString(int tamanho) {
		String texto = "";
		for (int i = 0; i < tamanho; i++) {
			texto = texto + i;//01,012,0123,01234...
		}
	}
	private static void concatStringBuilder(int tamanho) {
		StringBuilder sb = new StringBuilder(tamanho);
		for (int i = 0; i < tamanho; i++) {
			sb.append(i);//01,012,0123,01234...
		}
	}
	private static void concatStringBuffer(int tamanho) {
		StringBuffer sf = new StringBuffer(tamanho);
		for (int i = 0; i < tamanho; i++) {
			sf.append(i);//01,012,0123,01234...
		}
	}
}
