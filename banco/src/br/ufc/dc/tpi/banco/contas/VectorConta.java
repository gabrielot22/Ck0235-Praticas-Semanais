package br.ufc.dc.tpi.banco.contas;

import java.util.Vector;

public class VectorConta implements IRepositorioConta {
	private Vector<ContaAbstrata> contas;
	
	public void inserir(ContaAbstrata conta) {
		contas.add(conta);
	}

	public void remover(String numero) {
		for(int i = 0; i<contas.size();i++)
			if(contas.get(i).getnumero().equals(numero))
				contas.remove(i);
	}

	public ContaAbstrata procurar(String numero) {
		for(int i = 0; i<contas.size();i++)
			if(contas.get(i).getnumero().equals(numero))
				return contas.get(i);
		return null;
	}

	public ContaAbstrata[] listar() {
		ContaAbstrata[] aux = new ContaAbstrata[contas.size()];
		for(int i = 0; i<contas.size(); i++)
			aux[i] = contas.get(i);
		return aux;
	}

	public int tamanho() {
		return contas.size();
	}

}
