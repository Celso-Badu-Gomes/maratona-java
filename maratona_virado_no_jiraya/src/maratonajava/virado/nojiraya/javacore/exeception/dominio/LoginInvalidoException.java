package maratonajava.virado.nojiraya.javacore.exeception.dominio;

public class LoginInvalidoException extends Exception {
	
	public LoginInvalidoException() {
		// TODO Stub de construtor gerado automaticamente
		super("Login invalido");
	}
	public LoginInvalidoException(String message) {
		super(message);
	}
}
