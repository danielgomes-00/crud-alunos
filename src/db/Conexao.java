package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {
	
	// usuario
	private static final String USERNAME = "root";
	
	
	//senha
	private static final String PASSWORD = "123456";
	
	
	//caminho do banco , porta e nome do banco de dados
	private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/provan2";
	
	// conexão
	public static Connection createConnectionToMySQL() throws Exception {		
		Connection connection = DriverManager.getConnection(DATABASE_URL, USERNAME, PASSWORD);
		
		return connection;
	}
	
	public static void main(String[] args) throws Exception {
		Connection con = createConnectionToMySQL();
		
		if (con!=null) {
			System.out.println("Conexão obtida com sucesso!");
			con.close();
		}
	}
	
}
