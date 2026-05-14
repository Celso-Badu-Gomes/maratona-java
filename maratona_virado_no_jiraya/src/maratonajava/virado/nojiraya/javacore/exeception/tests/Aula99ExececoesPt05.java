package maratonajava.virado.nojiraya.javacore.exeception.tests;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;


public class Aula99ExececoesPt05 {
	public static void main(String[] args) throws IOException{
		
		criarNovoArquivo();
	}

	public static void criarNovoArquivo() throws IOException{
		Scanner s = new Scanner(System.in);
		
		String nomeArquivo;
		
		System.out.println("Digite o nome do arquivo: ");
		nomeArquivo = s.nextLine();
		
		File file = new File("arquivo\\"+nomeArquivo+".txt");
		try {
			boolean isCriado = file.createNewFile();
			if(isCriado == false) {
				System.out.println("Arquivo ja existente");
			}else {
				System.out.println("Novo Arquivo Criado. "+isCriado);
			}
			
		}catch(IOException e) {
			e.printStackTrace();
			throw e;
		}
		s.close();
	}
}