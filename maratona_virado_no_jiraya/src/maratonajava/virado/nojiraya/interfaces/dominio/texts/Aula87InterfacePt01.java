package maratonajava.virado.nojiraya.interfaces.dominio.texts;

import maratonajava.virado.nojiraya.interfaces.dominio.DataBaseLoader;
import maratonajava.virado.nojiraya.interfaces.dominio.DataLoader;
import maratonajava.virado.nojiraya.interfaces.dominio.FileLoader;

public class Aula87InterfacePt01 {
	public static void main(String[] args) {
		DataBaseLoader dataLoader = new DataBaseLoader();
		FileLoader fileLoader = new FileLoader();
			
		
		dataLoader.load();
		fileLoader.load();
		
		dataLoader.remove();
		fileLoader.remove();
		
		dataLoader.checkPermission();
		fileLoader.checkPermission();
		
		DataLoader.retrieveMaxDataSize();
		DataBaseLoader.retrieveMaxDataSize();

	}
}
