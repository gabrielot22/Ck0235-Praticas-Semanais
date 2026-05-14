package br.ufc.dc.tpi.banco.contas;

public abstract class ContaAbstrata {
	
	protected String numero;
	protected double saldo;
	
	public ContaAbstrata (double saldo, String numero) {
		this.saldo = saldo;
		this.numero = numero;
	}
	
	public abstract void debitar(double valor) throws SIException ;
	
	public abstract void creditar(double valor) ;
	
	public String getnumero() {
		return numero;
	}
	
	public double getsaldo() {
		return saldo;
	}
}
