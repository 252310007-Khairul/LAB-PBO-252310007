package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class FormRegister extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFullname;
	private JTextField textEmail;
	private JTextField txtPhone;
	private JRadioButton radioFemale;
	private JRadioButton radioMale;
	private JComboBox<String> selectCitizen;
	JOptionPane jop = new JOptionPane();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FormRegister frame = new FormRegister();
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
	public FormRegister() {
		setTitle("Register");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 330, 340);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		JPanel panel1 = new JPanel();
		panel1.setLayout(null);
		contentPane.add(panel1, BorderLayout.CENTER);

		JLabel lblFullname = new JLabel("Fullname");
		lblFullname.setBounds(22, 20, 80, 20);
		panel1.add(lblFullname);

		textFullname = new JTextField();
		textFullname.setBounds(105, 18, 175, 26);
		panel1.add(textFullname);

		JLabel lblEmail = new JLabel("Email");
		lblEmail.setBounds(22, 58, 80, 20);
		panel1.add(lblEmail);

		textEmail = new JTextField();
		textEmail.setBounds(105, 56, 175, 26);
		panel1.add(textEmail);

		JLabel lblPhone = new JLabel("Phone");
		lblPhone.setBounds(22, 96, 80, 20);
		panel1.add(lblPhone);

		txtPhone = new JTextField();
		txtPhone.setBounds(105, 94, 175, 26);
		panel1.add(txtPhone);

		JLabel lblGender = new JLabel("Gender");
		lblGender.setBounds(22, 134, 80, 20);
		panel1.add(lblGender);

		radioFemale = new JRadioButton("Female");
		radioFemale.setBounds(105, 132, 80, 24);
		panel1.add(radioFemale);

		radioMale = new JRadioButton("Male");
		radioMale.setBounds(190, 132, 80, 24);
		panel1.add(radioMale);

		ButtonGroup bg = new ButtonGroup();
		bg.add(radioFemale);
		bg.add(radioMale);

		JLabel lblCitizen = new JLabel("Citizenship");
		lblCitizen.setBounds(22, 172, 80, 20);
		panel1.add(lblCitizen);

		String country[] = { "Indonesia", "India", "Aus", "U.S.A", "England", "Newzealand" };
		selectCitizen = new JComboBox<String>(country);
		selectCitizen.setBounds(105, 170, 175, 26);
		panel1.add(selectCitizen);

		JButton btnSubmit = new JButton("Submit");
		btnSubmit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				handleSubmit();
			}
		});
		btnSubmit.setBounds(105, 214, 175, 32);
		panel1.add(btnSubmit);

		JLabel lblCopyright = new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER);
		lblCopyright.setForeground(Color.DARK_GRAY);
		contentPane.add(lblCopyright, BorderLayout.SOUTH);
	}

	private void handleSubmit() {
		String fullname = textFullname.getText().trim();
		String email = textEmail.getText().trim();
		String phone = txtPhone.getText().trim();
		String gender = "";
		if (radioFemale.isSelected()) {
			gender = "Female";
		} else if (radioMale.isSelected()) {
			gender = "Male";
		}
		String citizenship = selectCitizen.getSelectedItem().toString();

		if (fullname.isEmpty() || email.isEmpty() || phone.isEmpty() || gender.isEmpty()) {
			jop.showMessageDialog(contentPane, "Semua field harus diisi!", "Peringatan", jop.WARNING_MESSAGE);
			return;
		}

		FormLogin.akunList.add(new String[] { email, phone, fullname });

		String info = "Data anda adalah:\n"
				+ "Fullname: " + fullname + "\n"
				+ "Email: " + email + "\n"
				+ "Phone: " + phone + "\n"
				+ "Gender: " + gender + "\n"
				+ "Citizenship: " + citizenship;

		jop.showMessageDialog(contentPane, info, "Berhasil ditambahkan", jop.INFORMATION_MESSAGE);

		FormLogin login = new FormLogin();
		login.setVisible(true);
		dispose();
	}
}
