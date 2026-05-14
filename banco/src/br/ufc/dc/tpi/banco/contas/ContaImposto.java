package br.ufc.dc.tpi.banco.contas;

public class ContaImposto extends ContaAbstrata{
	
	public ContaImposto (double saldo, String numero) {
		super(saldo, numero);
	}

	public void debitar(double valor)throws SIException {
		if(saldo >= valor*(1+0.001))
			saldo = saldo - valor*(1 + 0.001);
		else
			throw new SIException(numero,saldo,valor);
	}

	public void creditar(double valor) {
		saldo = saldo + valor;
	}
}
