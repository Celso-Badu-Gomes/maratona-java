package maratonajava.virado.nojiraya.polimorfismo.dominio;

public class Tomate extends Produto{
	public static final double IMPOSTO_POR_CENTO = 0.06;
	private String Dta_validade;
	
	public Tomate(String nome, double valor) {
		super(nome, valor);
	}
	
	@Override
	public double calcularImposto() {
		System.out.println("Calculando o imposto do tomate...");
		return this.valor * IMPOSTO_POR_CENTO;
	}

	public String getDta_validade() {
		return Dta_validade;
	}
	public void setDta_validade(String dta_validade) {
		Dta_validade = dta_validade;
	}
}

