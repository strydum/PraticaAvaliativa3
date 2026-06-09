package src;

import java.util.Scanner;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.IOException;

public class Sistema {
	public static void main(String[] args) {
	
	try {
		BufferedReader rawlivros = new BufferedReader(new FileReader("livros.txt"));
		BufferedReader rawusuarios = new BufferedReader(new FileReader("usuarios.txt"));
		File rawemprestimos = new File("emprestimos.txt");
	}catch(IOException e){
		System.out.println("Erro");
	}
	}
	
	void cadastrarLivro() {
		Scanner s = new Scanner(System.in);
		System.out.println("Digite o codigo do livro ");
		int codigo = s.nextInt();
		System.out.println("Digite o titulo do livro ");
		String titulo = s.nextLine();
		System.out.println("Digite o autor do livro ");
		String autor = s.nextLine();
		System.out.println("Digite o ano do livro ");
		int ano = s.nextInt();
		Livro novo = new Livro(codigo, titulo, autor, ano);
	}
	
	void cadastrarUsuario() {
		Scanner s = new Scanner(System.in);
		System.out.println("Digite o id do usuario ");
		int id = s.nextInt();
		System.out.println("Digite o nome do usuario ");
		String nome = s.nextLine();
		System.out.println("Digite o email do usuario ");
		String email = s.nextLine();
		Usuario novo = new Usuario(id, nome, email);
		
	}
	
	ArrayList<Usuario> buscarUsuarioPorId() {
		
	}
	
	ArrayList<Usuario> buscarUsuarioPorNome() {
		
	}
	
	ArrayList<Livro> buscarLivroPorCodigo() {
		
	}
	
	ArrayList<Livro> buscarLivroPorAutor() {
		
	}
	
	void livrosCadastrados() {
		
	}
	
	void livrosDisponiveis() {
		
	}
	
	void livrosEmprestados() {
		
	}
	
	void livrosEmprestadosPorUsuario(Usuario a) {
		
	}
}
