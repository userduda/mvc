package controle;

import modelo.Paciente;
import visao.JanelaLogin;

public class ProgramaPrincipal {

	public static void main(String[] args) {
		
		JanelaLogin jan = new JanelaLogin();
		jan.setVisible(true);
		
		Paciente pac = new Paciente();
		
		PacienteControle pcon = new PacienteControle(jan, pac);
		
	}
	
}
