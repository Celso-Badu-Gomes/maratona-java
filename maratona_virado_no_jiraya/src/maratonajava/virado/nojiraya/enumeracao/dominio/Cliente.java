package maratonajava.virado.nojiraya.enumeracao.dominio;

public class Cliente {

	private String nome;
	private TipoCliente tipoCliente;
	private TipoPagamento tipoPagamento;
	
	public Cliente(String nome, TipoCliente tipoCliente, TipoPagamento tipoPagamento) {
		this.nome = nome;
		this.tipoCliente = tipoCliente;
		this.tipoPagamento = tipoPagamento;
	}

	@Override
	public String toString() {
		return "Cliente{"+"Nome: '"+nome+ '\''+",TipoCliente: "
				+ "tipoClienteInt=" +tipoCliente.getNomeRelatorio() + ", '"+tipoCliente+'\''+", TipoPagamento: "+tipoPagamento+'}';
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public TipoCliente getTipoCliente() {
		return tipoCliente;
	}
	public void setTipoCliente(TipoCliente tipoCliente) {
		this.tipoCliente = tipoCliente;
	}
	
	
	
	//forma comum...
	//private String tipo;
	//public final String PESSOA_FISICA = "PESSOA_FISICA";
	//public final String PESSOA_JURIDICA = "PESSOA_JURIDICA";
	
	
	
	
	/*
	 * FORMA ERRADA, DA CERTO, DA, MAS E ERRADA.
	 *
	public Cliente(String nome, String tipo) {
		if(!tipo.equals(PESSOA_FISICA) && !tipo.equals(PESSOA_JURIDICA)) {
			return;
		}
		this.nome = nome;
		this.tipo = tipo;
	}
	@Override
	public String toString() {
		return "Cliente{"+"Nome: '"+nome+ '\''+",Tipo: '"+tipo+'\''+'}';
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	*/
}
