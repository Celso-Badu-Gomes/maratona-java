package maratonajava.virado.nojiraya.javacore.classesUtilitariasIO;

import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Date;

public class Aula138File {
	public static void main(String[] args) {
		File file = new File("file.txt");
		// C:\\Users\\Celso\\git\\maratona-java\\maratona_virado_no_jiraya\\arquivo\\
		try {
			// criando um arqquivo
			boolean isCreated = file.createNewFile();
			System.out.println("Created " + isCreated);
			//caminho do arquivo
			System.out.println("path " + file.getName());
			//caminho absoluto do arquivo
			System.out.println("path absolute " + file.getAbsolutePath());
			//e diretorio ou nao
			System.out.println("is directory " + file.isDirectory());
			//e arquivo ou nao
			System.out.println("is file " + file.isFile());
			//foi modificado ou nao
			System.out.println("file heddem " + file.isHidden());
			// ver data de modificação do arquivo
			System.out.println("last modified: "
					+ Instant.ofEpochMilli(file.lastModified()).atZone(ZoneId.systemDefault()));

			// deletando um arquivo de maneira ideal
			boolean exists = file.exists();
			if (exists) {
				System.out.println("Deleted " + file.delete());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
