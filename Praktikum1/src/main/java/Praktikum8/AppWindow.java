package Praktikum8;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AppWindow extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField usernameField;
	private JPasswordField passwordField;
	private String username = "khairul";
	private String password = "khai123";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppWindow frame = new AppWindow();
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
	public AppWindow() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(128, 0, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel Username = new JLabel("Username");
		Username.setForeground(new Color(255, 255, 255));
		Username.setBounds(34, 32, 86, 14);
		contentPane.add(Username);
		
		usernameField = new JTextField();
		usernameField.setBounds(143, 30, 96, 17);
		contentPane.add(usernameField);
		usernameField.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(143, 75, 96, 17);
		contentPane.add(passwordField);
		
		JLabel Password = new JLabel("Password");
		Password.setForeground(new Color(255, 255, 255));
		Password.setBounds(34, 77, 86, 14);
		contentPane.add(Password);
		
		JButton loginButton = new JButton("Login");
		loginButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				handleLogin();
			}
		});
		loginButton.setBounds(35, 122, 204, 17);
		contentPane.add(loginButton);

	}
	
	private void handleLogin() {
		JOptionPane jop = new JOptionPane();
		String inputUsername = usernameField.getText();
		String inputPassword = new String(passwordField.getPassword());
		
		if (inputUsername.equals(inputUsername) & inputPassword.equals(password)) {
			jop.showMessageDialog(contentPane, "Anda berhasil login");
			return;
		}
		jop.showMessageDialog(contentPane, "Kredensial Salah");
	}
}
