package br.ufc.dc.tpi.banco;

import br.ufc.dc.tpi.banco.contas.*;

public class Main {

	public static void main(String[] args) {
		
		BancoArray banco = new BancoArray();
		
		ContaImposto a = new ContaImposto(350, "a");
		ContaPoupança b = new ContaPoupança(800,"b");
		
		banco.cadastrar(a);
		banco.cadastrar(b);
		
		banco.transferir("b", "a", 100);
		
		System.out.println(a.getsaldo());
		System.out.println(b.getsaldo());
		
		
		
	}

}
