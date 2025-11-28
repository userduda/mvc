package controle;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import dao.PacienteDAO;
import modelo.Paciente;
import visao.JanelaLogin;

public class PacienteControle implements ActionListener {

    private JanelaLogin janela;
    private Paciente paciente;
    private PacienteDAO pacienteDAO;
    
    public PacienteControle(JanelaLogin jan, Paciente pac) {
        janela = jan;
        paciente = pac;
        pacienteDAO = new PacienteDAO();
        registraListeners();
    }
    
    public void registraListeners() {
    	janela.getButtonAutenticar().addActionListener(this);
    	janela.getButtonLimpar().addActionListener(this);
    }
    
    public void autenticar() {
    	String usuario = janela.getTextUsuario().getText();
    	String senha = janela.getTextSenha().getText();
    	paciente.setUsuario(usuario);
    	paciente.setSenha(senha);
    	
    	if(!pacienteDAO.autenticarUsuario(paciente)) {
    		JOptionPane.showMessageDialog(janela, "Falha na Autenticação");
    	} else {
    		JOptionPane.showMessageDialog(janela, "Autenticação realizada com sucesso!");
    	}
    }

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getActionCommand().equals("Autenticar")) {
			autenticar();
		}
	}
}

