package maratonajava.virado.nojiraya.enumeracao.dominio;
//ENUMERAÇÃO
public enum TipoPagamento{
	
	//Sobrescrito de metodos na enumeracao
	DEBITO{
		@Override
		public double calcularDesconto(double valor) {
			return valor * 0.1;
		}
	}, CREDITO{
		@Override
		public double calcularDesconto(double valor) {
			return valor * 0.05;
		}
	};
	
	//metodo abstrato nao pode ter corpo"{}". serve apenas para ser sobrescrito
	public abstract double calcularDesconto(double valor); 
}