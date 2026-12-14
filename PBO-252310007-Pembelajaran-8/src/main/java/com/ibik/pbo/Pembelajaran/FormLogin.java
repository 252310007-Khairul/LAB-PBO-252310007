package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class FormLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField emailField;
	private JPasswordField passwordField;
	private JCheckBox chkRemember;
	JOptionPane jop = new JOptionPane();

	public static ArrayList<String[]> akunList = new ArrayList<String[]>();
	static {
		akunList.add(new String[] { "asdos.pbo@ibik.ac.id", "123456", "Asisten Dosen PBO" });
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FormLogin frame = new FormLogin();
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
	public FormLogin() {
		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 320, 230);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		JPanel panel1 = new JPanel();
		panel1.setLayout(null);
		contentPane.add(panel1, BorderLayout.CENTER);

		JLabel lblEmail = new JLabel("Email");
		lblEmail.setBounds(20, 20, 75, 20);
		panel1.add(lblEmail);

		emailField = new JTextField();
		emailField.setBounds(105, 18, 175, 24);
		panel1.add(emailField);
		emailField.setColumns(10);

		JLabel lblPassword = new JLabel("Password");
		lblPassword.setBounds(20, 56, 75, 20);
		panel1.add(lblPassword);

		passwordField = new JPasswordField();
		passwordField.setBounds(105, 54, 175, 24);
		panel1.add(passwordField);

		chkRemember = new JCheckBox("Remember password ?");
		chkRemember.setBounds(105, 86, 175, 22);
		panel1.add(chkRemember);

		JButton btnRegister = new JButton("Register");
		btnRegister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				FormRegister register = new FormRegister();
				register.setVisible(true);
				dispose();
			}
		});
		btnRegister.setBounds(105, 118, 84, 26);
		panel1.add(btnRegister);

		JButton btnLogin = new JButton("Login");
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				handleLogin();
			}
		});
		btnLogin.setBounds(196, 118, 84, 26);
		panel1.add(btnLogin);

		JLabel lblCopyright = new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER);
		lblCopyright.setForeground(Color.DARK_GRAY);
		contentPane.add(lblCopyright, BorderLayout.SOUTH);
	}

	private void handleLogin() {
		String inputEmail = emailField.getText().trim();
		String inputPassword = new String(passwordField.getPassword());

		if (inputEmail.isEmpty() || inputPassword.isEmpty()) {
			jop.showMessageDialog(contentPane, "Email dan Password tidak boleh kosong!", "Peringatan",
					jop.WARNING_MESSAGE);
			return;
		}

		for (int i = 0; i < akunList.size(); i++) {
			String[] akun = akunList.get(i);
			if (akun[0].equalsIgnoreCase(inputEmail) && akun[1].equals(inputPassword)) {
				jop.showMessageDialog(contentPane, "Selamat datang " + akun[2], "Data ditemukan",
						jop.INFORMATION_MESSAGE);
				Latihan05 dashboard = new Latihan05();
				dashboard.setVisible(true);
				dispose();
				return;
			}
		}

		jop.showMessageDialog(contentPane, "Email atau Password salah!", "Data tidak ditemukan",
				jop.ERROR_MESSAGE);
	}
}
