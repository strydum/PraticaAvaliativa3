package src;

import java.util.Date;

public class Emprestimo {
	Usuario usuario;
	Livro livro;
	Date dataEmprestimo;
	Date dataPrevista;
	public Emprestimo(Usuario usuario, Livro livro, Date dataEmprestimo, Date dataPrevista) {
		super();
		this.usuario = usuario;
		this.livro = livro;
		this.dataEmprestimo = dataEmprestimo;
		this.dataPrevista = dataPrevista;
	}
	
}
