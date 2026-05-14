package br.ufc.dc.tpi.banco.contas;

public class ContaPoupança extends Conta{
	
	public ContaPoupança(double saldo,String numero) {
		super(saldo,numero);
	}
	
	public void renderJuros(double taxa) {
		creditar(getsaldo()*taxa);
	}
}
