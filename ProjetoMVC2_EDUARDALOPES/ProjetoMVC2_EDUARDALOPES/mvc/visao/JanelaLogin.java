package visao;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.ImageIcon;

public class JanelaLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textUsuario;
	private JTextField textSenha;
	
	private JButton buttonAutenticar;
	private JButton buttonLimpar;
	private JLabel labelUsuario;
	private JLabel labelSenha;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JanelaLogin frame = new JanelaLogin();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public JanelaLogin() {
		setTitle("Tela Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 321, 252);
		contentPane = new JPanel();
		contentPane.setBackground(Color.PINK);
		contentPane.setForeground(Color.PINK);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new MigLayout("", "[290.00px]", "[][][][][31px][]"));
		
		labelUsuario = new JLabel("Usuário");
		labelUsuario.setFont(new Font("Tahoma", Font.BOLD, 25));
		contentPane.add(labelUsuario, "cell 0 0,alignx center,aligny center");
		
		textUsuario = new JTextField();
		textUsuario.setFont(new Font("Tahoma", Font.PLAIN, 11));
		contentPane.add(textUsuario, "cell 0 1,alignx center,aligny center");
		textUsuario.setColumns(10);
		
		labelSenha = new JLabel("Senha");
		labelSenha.setFont(new Font("Tahoma", Font.BOLD, 25));
		contentPane.add(labelSenha, "cell 0 2,alignx center,aligny center");
		
		textSenha = new JTextField();
		textSenha.setFont(new Font("Tahoma", Font.PLAIN, 11));
		contentPane.add(textSenha, "cell 0 3,alignx center,aligny center");
		textSenha.setColumns(10);
		
		JPanel panel = new JPanel();
		panel.setForeground(Color.PINK);
		panel.setBackground(Color.PINK);
		contentPane.add(panel, "cell 0 5,alignx center,aligny center");
		
		buttonAutenticar = new JButton("Autenticar");
		buttonAutenticar.setFont(new Font("Tahoma", Font.PLAIN, 11));
		panel.add(buttonAutenticar);
		
		buttonLimpar = new JButton("Limpar");
		buttonLimpar.setFont(new Font("Tahoma", Font.PLAIN, 11));
		panel.add(buttonLimpar);

	}

	public JButton getButtonAutenticar() {
		return buttonAutenticar;
	}

	public void setButtonAutenticar(JButton buttonAutenticar) {
		this.buttonAutenticar = buttonAutenticar;
	}

	public JButton getButtonLimpar() {
		return buttonLimpar;
	}

	public void setButtonLimpar(JButton buttonLimpar) {
		this.buttonLimpar = buttonLimpar;
	}

	public JTextField getTextUsuario() {
		return textUsuario;
	}

	public void setTextUsuario(JTextField textUsuario) {
		this.textUsuario = textUsuario;
	}

	public JTextField getTextSenha() {
		return textSenha;
	}

	public void setTextSenha(JTextField textSenha) {
		this.textSenha = textSenha;
	}

	public JLabel getLabelUsuario() {
		return labelUsuario;
	}

	public void setLabelUsuario(JLabel labelUsuario) {
		this.labelUsuario = labelUsuario;
	}

	public JLabel getLabelSenha() {
		return labelSenha;
	}

	public void setLabelSenha(JLabel labelSenha) {
		this.labelSenha = labelSenha;
	}
	
public void limpaCampos() {
		
		textUsuario.setText("");
		textSenha.setText("");
	}

}
