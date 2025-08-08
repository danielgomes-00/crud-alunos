package view;

import dao.DaoUsuario;
import modelo.Usuario;

public class FormSelect {

	public static void main(String[] args) {
		DaoUsuario daoUsuario = new DaoUsuario();
		
		for(Usuario c : daoUsuario.getUsuarios() ) {
			System.out.println("ID: " + c.getId());
			System.out.println("Nome: " + c.getNome());
			System.out.println("Email: " + c.getEmail());
			System.out.println("Idade: " + c.getIdade());
			System.out.println();
		}

	}

}
