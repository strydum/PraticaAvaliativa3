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
	
	ArrayList<Usuario> buscarUsuarioPorId(ArrayList<Usuario> l) {
		Scanner s = new Scanner(System.in);
		ArrayList<Usuario> r = new ArrayList<Usuario>();
		System.out.println("Digite o id do(s) usuário(s) pra ser pesquisado ");
		int indice = s.nextInt();
		for(int i = 0; i<l.size(); i++) {
			if (l.get(i).id == indice) {
				r.add(l.get(i));
			}
		}
		
		return r;
		
	}
	
	ArrayList<Usuario> buscarUsuarioPorNome(ArrayList<Usuario> l) {
		Scanner s = new Scanner(System.in);
		ArrayList<Usuario> r = new ArrayList<Usuario>();
		System.out.println("Digite o nome do(s) usuário(s) pra ser pesquisado ");
		String nome = s.nextLine();
		for(int i = 0; i<l.size(); i++) {
			if (l.get(i).nome == nome) {
				r.add(l.get(i));
			}
		}
		
		return r;
		
	}
	
	ArrayList<Livro> buscarLivroPorCodigo(ArrayList<Livro> l) {
		Scanner s = new Scanner(System.in);
		ArrayList<Livro> r = new ArrayList<Livro>();
		System.out.println("Digite o codigo do(s) livro(s) pra ser pesquisado ");
		int codigo = s.nextInt();
		for(int i = 0; i<l.size(); i++) {
			if (l.get(i).codigo == codigo) {
				r.add(l.get(i));
			}
		}
		
		return r;
		
	}
	
	ArrayList<Livro> buscarLivroPorAutor(ArrayList<Livro> l) {
		Scanner s = new Scanner(System.in);
		ArrayList<Livro> r = new ArrayList<Livro>();
		System.out.println("Digite o nome do autor do(s) livro(s) pra ser pesquisado ");
		String autor = s.nextLine();
		for(int i = 0; i<l.size(); i++) {
			if (l.get(i).autor == autor) {
				r.add(l.get(i));
			}
		}
		
		return r;
		
	}
	
	void livrosCadastrados(ArrayList<Livro> l) {
		for (int i=0; i<l.size(); i++) {
			System.out.println("O codigo do livro é " + l.get(i).codigo);
			System.out.println("O titulo do livro é " + l.get(i).titulo);
			System.out.println("O autor do livro é " + l.get(i).autor);
			System.out.println("O ano do livro é " + l.get(i).ano);
			System.out.println("O livro ser disponivel é " + l.get(i).disponivel);
		}
	}
	
	void livrosDisponiveis(ArrayList<Livro> l) {
		for (int i=0; i<l.size(); i++) {
			if (l.get(i).disponivel) {
				System.out.println("O codigo do livro é " + l.get(i).codigo);
				System.out.println("O titulo do livro é " + l.get(i).titulo);
				System.out.println("O autor do livro é " + l.get(i).autor);
				System.out.println("O ano do livro é " + l.get(i).ano);
			}
		}
	}
	
	void livrosEmprestados(ArrayList<Livro> l) {
		for (int i=0; i<l.size(); i++) {
			if (!l.get(i).disponivel) {
				System.out.println("O codigo do livro é " + l.get(i).codigo);
				System.out.println("O titulo do livro é " + l.get(i).titulo);
				System.out.println("O autor do livro é " + l.get(i).autor);
				System.out.println("O ano do livro é " + l.get(i).ano);
			}
		}
		
	}
	
	void livrosEmprestadosPorUsuario(Usuario a) {
		
	}
}
