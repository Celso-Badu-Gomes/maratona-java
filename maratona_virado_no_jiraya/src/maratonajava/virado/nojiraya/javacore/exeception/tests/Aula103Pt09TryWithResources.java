package maratonajava.virado.nojiraya.javacore.exeception.tests;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

import maratonajava.virado.nojiraya.javacore.exeception.dominio.Leitor1;
import maratonajava.virado.nojiraya.javacore.exeception.dominio.Leitor2;

public class Aula103Pt09TryWithResources {
	public static void main(String[] args) {
		lerAqrquivo();
	}
	//modo melhorado estudado na aula 
	public static void lerAqrquivo() {
		try (Leitor1 leitor1 = new Leitor1();
			 Leitor2 leitor2 = new Leitor2()) {
			
		} catch (IOException e) {
			
		}
	}
	//modo de exemplo atual
	public static void lerArquivo2() {
		Reader reader = null;
		try {
			reader = new BufferedReader(new FileReader("teste.txt"));
		}catch (FileNotFoundException e ){
			e.printStackTrace();
		} finally {
			try {
				if (reader != null) {
					reader.close();
				}
			} catch (IOException exception) {
				exception.printStackTrace();
			}
		}
	}
}
