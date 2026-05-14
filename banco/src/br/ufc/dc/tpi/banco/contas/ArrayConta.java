package br.ufc.dc.tpi.banco.contas;

public class ArrayConta implements IRepositorioConta{
	private ContaAbstrata[] contas;
	private int index = 0;
	
	public ArrayConta() {
		contas = new ContaAbstrata[50];
	}
	
	public void inserir(ContaAbstrata conta) {
		contas[index] = conta;
		index++;
	}

	public void remover(String numero) {
		int i = 0;
		while(!contas[i].getnumero().equals(numero))
			i++;
		for(;i< index-1;i++)
			contas[i] = contas[i+1];
		contas[index-1] = null;
		index--;
		
	}

	public ContaAbstrata procurar(String numero) {
		int i = 0;
		boolean find = false;
		while((!find) && (i<index)) {
			if (contas[i].getnumero().equals(numero))
				find = true;
			else
				i++;
		}
		if (!find) {
			System.out.println("Conta " + numero + " Inexistente");
			return null;
		}
		return contas[i];
	}

	public ContaAbstrata[] listar() {
		return contas;
	}

	public int tamanho() {
		return index;
	}

}
