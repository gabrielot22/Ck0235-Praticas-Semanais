package br.ufc.dc.tpi.banco;

import br.ufc.dc.tpi.banco.contas.*;

public class BancoIndependente implements IBanco{
	private IRepositorioConta contas;
	
	public void BancoIndepedente(IRepositorioConta contas) {
		this.contas= contas;	
	}
	
	public void cadastrar (ContaAbstrata conta) {
		contas.inserir(conta);
	}
	
	public ContaAbstrata search(String numero) throws CIException{
		ContaAbstrata aux = contas.procurar(numero);
		if ( aux == null)
			System.out.println("Conta Inexistente");
		return aux;
	}
	
	public void creditar (String numero, double valor) throws CIException {
		try {ContaAbstrata conta = search(numero);
			conta.creditar(valor);
		} 
		catch (CIException cien) {
			System.out.println(cien.getMessage());
		}	
	}
	
	public void debitar (String numero, double valor) throws SIException, CIException {
		try {ContaAbstrata conta = search(numero);
			if (conta != null)
				try {conta.debitar(valor);
				} 
				catch (SIException cien) {
					System.out.println(cien.getMessage());
				}
		} 
		catch(CIException sie) {
					System.out.println(sie.getMessage());
				}
		}	
	
	public double saldo (String numero) throws CIException{
		ContaAbstrata conta = search(numero);
		if (conta != null)
			return conta.getsaldo();	
		return 0;
	}
	
	public void transferir (String origem, String destino, double valor) throws CIException{
		ContaAbstrata conta1 = search(origem);
		ContaAbstrata conta2 = search(destino);
		if (conta1 != null && conta2 != null)
			conta1.debitar(valor);
			conta2.creditar(valor);
	}

	public double saldoTotal() {
		double soma = 0;
		ContaAbstrata[] aux = contas.listar();
		for ( int i = 0; i < contas.tamanho();i++) {
			soma  += aux[i].getsaldo(); 	
		}
		return soma;
	}

	public int numeroContas() {
		return contas.tamanho();
	}
	
}
