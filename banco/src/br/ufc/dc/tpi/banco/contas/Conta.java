package br.ufc.dc.tpi.banco.contas;

public class Conta extends ContaAbstrata {

	public Conta(double saldo, String numero) {
		super(saldo, numero);
	}

	public void creditar( double valor) {
		saldo += valor;
	}
	
	public void debitar( double valor) throws SIException {
		if(saldo >= valor)
			saldo -= valor;
		else
			throw new SIException(numero,saldo,valor);			
	}
}
