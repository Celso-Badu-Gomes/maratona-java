package maratonajava.virado.nojiraya.enumeracao.dominio;

public enum TipoCliente {
	PESSOA_FISICA(1, "Pessoa Fisica"),
	PESSOA_JURIDICA(2, "Pessoa Juridica");
	
	//aqui pode ser usado sem ser um final, no entanto tem 
	//que deixar a classe privado e criar um get.
	public final int valor;
	private String nomeRelatorio;
	
	TipoCliente(int valor, String nomeRelatorio){
		this.valor = valor;
		this.nomeRelatorio = nomeRelatorio;
	}
	public static TipoCliente tipoClientePorNomeRelatorio(String nomeRelatorio) {
		for (TipoCliente tipoCliente : values()) {
			if(tipoCliente.getNomeRelatorio().equals(nomeRelatorio)) {
				return tipoCliente;
			}
		}
		return null;
	}
	
	public String getNomeRelatorio() {
		return nomeRelatorio;
	}
	public int getValor() {return valor;}

}
