package br.ufc.dc.tpi.banco;

import br.ufc.dc.tpi.banco.contas.*;

public interface IBanco {
	public double saldoTotal();
	public int numeroContas();
	public void cadastrar(ContaAbstrata conta);
	public ContaAbstrata search(String numero) throws CIException;
	public void creditar (String numero, double valor) throws CIException;
	public void debitar (String numero, double valor) throws SIException, CIException;
	public double saldo (String numero) throws CIException;
	public void transferir (String origem, String destino, double valor) throws SIException, CIException;
}
