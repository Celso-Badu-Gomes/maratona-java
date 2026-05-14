package maratonajava.virado.nojiraya.javacore.exeception.tests;

import java.io.FileNotFoundException;
import java.sql.SQLException;

public class Aula102Pt08MultCachEmLinha {
	public static void main(String[] args) {
		//codigo da aula anterior otimizado
		
		try {
			throw new RuntimeException();
		} catch (ArrayIndexOutOfBoundsException | IllegalArgumentException | ArithmeticException e) {
			System.out.println("Dento do ArrayIndexOutOfBoundsException | IllegalArgumentException | ArithmeticException");
		} catch (RuntimeException e) {
			System.out.println("Dentro do RuntimeException");
		}
		
		
		try {
			talvezLanceException();
		} catch (Exception e) {
			e = new RuntimeException();
			e.printStackTrace();
		}	
	}
	private static void talvezLanceException() throws SQLException, FileNotFoundException{
		
	}
		
}
