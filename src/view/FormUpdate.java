package view;

import dao.DaoUsuario;
import modelo.Usuario;

public class FormUpdate {

	public static void main(String[] args) {	
		DaoUsuario daoUsuario = new DaoUsuario();
		
		Usuario usuario = new Usuario();
		usuario.setNome("Daniel Jeronimo");
		usuario.setEmail("danielteste@gmail.com");
		usuario.setIdade(35);
		usuario.setId(2);
		
		daoUsuario.atualizarAluno(usuario);
		System.out.println("Registro atualizado com sucesso !");
	}
}
