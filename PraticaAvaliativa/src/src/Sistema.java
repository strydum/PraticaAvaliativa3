package src;

import java.util.Scanner;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.IOException;
import java.text.SimpleDateFormat;


public class Sistema {

	private static final SimpleDateFormat SDF = new SimpleDateFormat("dd-MM-yyyy");
	public static void main(String[] args) throws ArquivoInvalidoException {
	ArrayList<Usuario> usuarios = null;
	ArrayList<Livro> livros = null;
	ArrayList<Emprestimo> emprestimos = null;
	System.out.println("Teste");
	try {
		BufferedReader rawlivros = new BufferedReader(new FileReader("livros.txt"));
		BufferedReader rawusuarios = new BufferedReader(new FileReader("usuarios.txt"));
		BufferedReader rawemprestimos = new BufferedReader(new FileReader("emprestimos.txt"));
		String line;
			while ((line = rawlivros.readLine()) != null ) {
				String info[] = line.split(";");
				Livro l = new Livro(Integer.parseInt(info[0]), info[1], info[2], Integer.parseInt(info[3]), Boolean.parseBoolean(info[4]));
				livros.add(l);
			}while ((line = rawusuarios.readLine()) != null ) {
				String info[] = line.split(";");
				Usuario u = new Usuario(Integer.parseInt(info[0]), info[1], info[2]);
				usuarios.add(u);
			}while ((line = rawemprestimos.readLine()) != null ) {
				String info[] = line.split(";");
				try {
					Emprestimo e = new Emprestimo(new Usuario(Integer.parseInt(info[0]), info[1], info[2]), new Livro(Integer.parseInt(info[3]), info[4], info[5], Integer.parseInt(info[6]), Boolean.parseBoolean(info[7])), SDF.parse(info[8]), SDF.parse(info[9]));
					emprestimos.add(e);
				}catch(Exception e) {
					System.out.println("Deu errado ");
				}
			}
	}catch(IOException e){
		throw new ArquivoInvalidoException();
	}
	}

	void salvar(ArrayList<Usuario> usuarios, ArrayList<Livro> livros, ArrayList<Emprestimo> emprestimos){
		String saveUsuarios = null;
		String saveLivros = null;
		String saveEmprestimos = null;
		for (int i = 0; i<usuarios.size(); i++){
			saveUsuarios = saveUsuarios + "\n" + String.valueOf(usuarios.get(i).id) + usuarios.get(i).nome + usuarios.get(i).email;
		}
		for (int i = 0; i<livros.size(); i++){
			saveLivros = saveLivros + "\n" + String.valueOf(livros.get(i).codigo) + livros.get(i).titulo + livros.get(i).autor + String.valueOf(livros.get(i).ano) + String.valueOf(livros.get(i).disponivel);
		}
		for (int i = 0; i<emprestimos.size(); i++){
			saveEmprestimos = saveEmprestimos + "\n" + String.valueOf(emprestimos.get(i).usuario.id) + emprestimos.get(i).usuario.nome + emprestimos.get(i).usuario.email + String.valueOf(emprestimos.get(i).livro.codigo) + emprestimos.get(i).livro.titulo + emprestimos.get(i).livro.autor + String.valueOf(emprestimos.get(i).livro.ano) + String.valueOf(emprestimos.get(i).livro.disponivel) + emprestimos.get(i).dataEmprestimo.toString() + emprestimos.get(i).dataPrevista.toString();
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
		Livro novo = new Livro(codigo, titulo, autor, ano, true);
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
	
	ArrayList<Usuario> buscarUsuarioPorId(ArrayList<Usuario> l) throws UsuarioNaoEncontradoException{
		Scanner s = new Scanner(System.in);
		ArrayList<Usuario> r = new ArrayList<Usuario>();
		System.out.println("Digite o id do(s) usuário(s) pra ser pesquisado ");
		int indice = s.nextInt();
		for(int i = 0; i<l.size(); i++) {
			if (l.get(i).id == indice) {
				r.add(l.get(i));
			}
		}
		if (r.size() == 0) {
			throw new UsuarioNaoEncontradoException();
		}
		return r;
		
	}
	
	ArrayList<Usuario> buscarUsuarioPorNome(ArrayList<Usuario> l) throws UsuarioNaoEncontradoException {
		Scanner s = new Scanner(System.in);
		ArrayList<Usuario> r = new ArrayList<Usuario>();
		System.out.println("Digite o nome do(s) usuário(s) pra ser pesquisado ");
		String nome = s.nextLine();
		for(int i = 0; i<l.size(); i++) {
			if (l.get(i).nome == nome) {
				r.add(l.get(i));
			}
		}
		if (r.size() == 0) {
			throw new UsuarioNaoEncontradoException();
		}
		return r;
		
	}
	
	ArrayList<Livro> buscarLivroPorCodigo(ArrayList<Livro> l) throws LivroNaoEncontradoException{
		Scanner s = new Scanner(System.in);
		ArrayList<Livro> r = new ArrayList<Livro>();
		System.out.println("Digite o codigo do(s) livro(s) pra ser pesquisado ");
		int codigo = s.nextInt();
		for(int i = 0; i<l.size(); i++) {
			if (l.get(i).codigo == codigo) {
				r.add(l.get(i));
			}
		}
		if (r.size() == 0) {
			throw new LivroNaoEncontradoException();
		}
		return r;
		
	}
	
	ArrayList<Livro> buscarLivroPorAutor(ArrayList<Livro> l) throws LivroNaoEncontradoException{
		Scanner s = new Scanner(System.in);
		ArrayList<Livro> r = new ArrayList<Livro>();
		System.out.println("Digite o nome do autor do(s) livro(s) pra ser pesquisado ");
		String autor = s.nextLine();
		for(int i = 0; i<l.size(); i++) {
			if (l.get(i).autor == autor) {
				r.add(l.get(i));
			}
		}
		if (r.size() == 0) {
			throw new LivroNaoEncontradoException();
		}
		return r;
		
	}
	
	void realizarEmprestimo(Usuario u, Livro l) {
		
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
	
	void livrosEmprestadosPorUsuario(Usuario a, ArrayList<Emprestimo> e) {
		for (int i = 0; i<e.size(); i++) {
			if (e.get(i).usuario.equals((a))) {
				System.out.println("Os livros emprestados pelo usuários foram: ");
				System.out.println("Codigo do livro" + e.get(i).livro.codigo);
				System.out.println("Titulo do livro" + e.get(i).livro.titulo);
				System.out.println("Autor do livro" + e.get(i).livro.autor);
				System.out.println("Ano do livro" + e.get(i).livro.ano);
			}
		}
		
	}
}
