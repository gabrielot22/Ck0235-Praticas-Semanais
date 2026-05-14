package br.ufc.dc.tpi.banco.contas;

public class SIException extends Exception {
	private String numero;
	private double saldo;
	
	public SIException (String numero, double saldo, double valor) {
		super( "Saldo Insuficiente");
		this.numero = numero;
		this.saldo = saldo;
	}
	
	public double saldoConta() {
		return saldo;
	}
	
	public String numeroConta() {
		return numero;
	}
}
