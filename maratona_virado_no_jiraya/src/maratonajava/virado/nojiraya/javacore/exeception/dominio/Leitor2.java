package maratonajava.virado.nojiraya.javacore.exeception.dominio;

import java.io.Closeable;
import java.io.IOException;

public class Leitor2 implements Closeable{

	@Override
	public void close() throws IOException {
		// TODO Stub de método gerado automaticamente
		System.out.println("Fechando leitor 2");
	}
	
}
