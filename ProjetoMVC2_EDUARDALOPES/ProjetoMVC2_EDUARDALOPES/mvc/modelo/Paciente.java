package modelo;

import java.util.LinkedList;

public class Paciente {
	
	private String usuario;
	private String senha;
	
	public Paciente(String usuario, String senha) {
		super();
		this.usuario = usuario;
		this.senha = senha;
	}

	public Paciente() {
		
	}
	
	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}
	
	public LinkedList verificaAtributos() {
		LinkedList lista = new LinkedList();

		if (usuario.isEmpty()) {
			lista.add("usuario");
		}
		if (senha.isEmpty()) {
			lista.add("senha");
		}
		return lista;
	}
	
	public String toString() {
		return usuario + "#" + senha;
	}

}
