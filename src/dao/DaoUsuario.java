package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.Conexao;
import modelo.Usuario;

public class DaoUsuario {
	
	public void inserirAluno(Usuario aluno) {
		
		String sql = "INSERT INTO aluno(nome, email, idade) VALUES (?, ?, ?)";
		
		Connection conn = null;
		PreparedStatement pstm = null;
		
		try {
			conn = Conexao.createConnectionToMySQL();
			
			pstm = (PreparedStatement) conn.prepareStatement(sql);
			pstm.setString(1, aluno.getNome());
			pstm.setString(2, aluno.getEmail());
			pstm.setInt(3, aluno.getIdade());
			
			pstm.execute();
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				if(pstm!=null) {
					pstm.close();
				}
				if(conn!=null) {
					conn.close();
				}
			}catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	public List<Usuario> getUsuarios() {
        
        String sql = "SELECT * FROM aluno";
        
        List<Usuario> usuarios = new ArrayList<Usuario>();
        
        Connection conn = null;
        PreparedStatement pstm = null;
        ResultSet rset = null;
        
        try {
            conn = Conexao.createConnectionToMySQL();
            pstm = conn.prepareStatement(sql);
            rset = pstm.executeQuery();
            
            while (rset.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rset.getInt("id"));
                usuario.setNome(rset.getString("nome"));
                usuario.setEmail(rset.getString("email"));
                usuario.setIdade(rset.getInt("idade"));
                
                usuarios.add(usuario);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rset != null) {
                    rset.close();
                }
                if (pstm != null) {
                    pstm.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return usuarios;
    }   
	
	public void atualizarAluno(Usuario aluno) {
		String sql = "UPDATE aluno SET nome = ?, email = ?, idade = ? " +
						"WHERE id = ?";
		
		Connection conn = null;
		PreparedStatement pstm = null;
		
		try {
			conn = Conexao.createConnectionToMySQL();
			pstm = (PreparedStatement) conn.prepareStatement(sql);
			
			pstm.setString(1, aluno.getNome());
			pstm.setString(2, aluno.getEmail());
			pstm.setInt(3, aluno.getIdade());
			
			pstm.setInt(4, aluno.getId());
			
			pstm.execute();
			
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				if(pstm!=null) {
					pstm.close();
				}
				if(conn!=null) {
					conn.close();
				}
			}catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	public void deletarAluno(int id) {
		String sql = "DELETE FROM aluno WHERE id = ?";
		
		Connection conn = null;	
		PreparedStatement pstm = null;
		
		try {
			conn = Conexao.createConnectionToMySQL();
			pstm = (PreparedStatement) conn.prepareStatement(sql);
			
			pstm.setInt(1, id);
			pstm.execute();
			
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				if(pstm!=null) {
					pstm.close();
				}
				if(conn != null) {
					conn.close();
				}
			}catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	public List<Usuario> getPesquisarPorNome(String nome) {
	    String sql = "SELECT * FROM aluno WHERE nome LIKE ?";
	    List<Usuario> usuarios = new ArrayList<>();
	    Connection conn = null;
	    PreparedStatement pstm = null;
	    ResultSet rset = null;
	    
	    try {
	        conn = Conexao.createConnectionToMySQL();
	        pstm = conn.prepareStatement(sql);
	        pstm.setString(1, "%" + nome + "%"); // Define o parâmetro do nome fornecido com LIKE para pesquisa parcial
	        rset = pstm.executeQuery();
	        
	        while (rset.next()) {
	            Usuario usuario = new Usuario();
	            usuario.setId(rset.getInt("id"));
	            usuario.setNome(rset.getString("nome"));
	            usuario.setEmail(rset.getString("email"));
	            usuario.setIdade(rset.getInt("idade"));
	            usuarios.add(usuario);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (rset != null) {
	                rset.close();
	            }
	            if (pstm != null) {
	                pstm.close();
	            }
	            if (conn != null) {
	                conn.close();
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    return usuarios;
	}
}
