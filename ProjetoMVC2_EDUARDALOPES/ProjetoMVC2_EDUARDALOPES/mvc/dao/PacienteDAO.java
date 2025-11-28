package dao;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.JOptionPane;

import modelo.Paciente;

public class PacienteDAO {

	public PacienteDAO() {
		
	}
	
	public boolean autenticarUsuario(Paciente p) {
		FileReader fr = null;
		BufferedReader br = null;
		
		try {
			File arq = new File("resouces\\arquivos\\senhas.txt");
			fr = new FileReader(arq);
			br = new BufferedReader(fr);
			
			String linha = null;
			String[] campos = new String[2];
			
			while((linha = br.readLine())!=null) {
				campos = linha.split("#");
				
				if(campos[0].equals(p.getUsuario()) && campos[1].equals(p.getSenha())) {
					return true;
				}
			}
			
		} catch (FileNotFoundException e) {
			// TODO: handle exception
			return false;
		} catch (IOException e) {
			return false;
		}
		
		finally {
			try {
				br.close();
				fr.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
		return false;
	}
    
}