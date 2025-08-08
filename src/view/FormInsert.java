package view;

import dao.DaoUsuario;
import modelo.Usuario;

public class FormInsert {

	public static void main(String[] args) {	
		DaoUsuario daoUsuario = new DaoUsuario();
		
		Usuario usuario = new Usuario();
		usuario.setNome("Vinicius Silva");
		usuario.setEmail("vinicimvidaloka@gmail.com");
		usuario.setIdade(30);
		
		daoUsuario.inserirAluno(usuario);
		
		System.out.println("Registro inserido com sucesso !");
	}
}
