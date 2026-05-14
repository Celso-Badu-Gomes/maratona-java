package maratonajava.virado.nojiraya.javacore.exeception.tests;

import java.util.Scanner;

import maratonajava.virado.nojiraya.javacore.exeception.dominio.LoginInvalidoException;

public class Aula104Pt10ExeCustomizadas {
	public static void main(String[] args) {
		try {
			logar();
		} catch (LoginInvalidoException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	private static void logar() throws LoginInvalidoException{
		Scanner teclado = new Scanner(System.in);
		
		String usernameDB = "Goku";
		String senhaDB = "ssj";
		
		System.out.print("usuario: ");
		String userNameDigitado = teclado.nextLine();
		System.out.print("senha: ");
		String senhaDigitada = teclado.nextLine();
		
		if(!usernameDB.equals(userNameDigitado) || !senhaDB.equals(senhaDigitada)) {
			throw new LoginInvalidoException("Usuario ou senha invalidos!");
		}
		System.out.println("Usuario logado com sucesso!");
		teclado.close();
	}

}
