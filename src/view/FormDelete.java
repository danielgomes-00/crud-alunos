package view;

import dao.DaoUsuario;

public class FormDelete {

	public static void main(String[] args) {
		DaoUsuario daoUsuario = new DaoUsuario();
		
		daoUsuario.deletarAluno(2);
		System.out.println("Aluno deletado com sucesso !");
	}

}
