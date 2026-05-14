package br.ufc.dc.tpi.banco.contas;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ContaFile {
	private File diretorio;
	private String fileName;
	
	public ContaFile(String diretorio, String fileName) {
		this.diretorio = new File(diretorio);
		this.fileName = fileName;
	}
	
	public void SalvaConta(IRepositorioConta conta) {
		ContaAbstrata[] contas = conta.listar();
		try {
			String pathFile = diretorio.getAbsolutePath() + "/" + fileName;
			FileWriter arquivo = new FileWriter(pathFile);
			PrintWriter gravador = new PrintWriter(arquivo);
			for( int i = 0; i < conta.tamanho(); i++) {
				gravador.println("Conta:" + contas[i].getnumero() + 
						         "; Saldo: " + contas[i].getsaldo());
			}
			gravador.close();
		}
		catch (IOException ioe) {
			ioe.printStackTrace();
		}
	
	}
	
	public void RemoverConta(IRepositorioConta conta) {}

	
	
	
	public void directoryExist () {
		if(!diretorio.isDirectory())
			diretorio.mkdir();
	}

}


