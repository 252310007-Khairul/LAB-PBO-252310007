package com.ibik.pbo.Pembelajaran;

import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class Latihan01 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	JOptionPane jop = new JOptionPane();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Latihan01 frame = new Latihan01();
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
	public Latihan01() {
		setTitle("Latihan 01");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 260, 135);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 10));

		JButton btnHalo = new JButton("ハロー");
		btnHalo.setFocusPainted(false);
		btnHalo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				jop.showMessageDialog(contentPane, "ハロー is a word for 'Hello'",
						"You just click ハロー", jop.INFORMATION_MESSAGE);
			}
		});
		contentPane.add(btnHalo);

		JButton btnThukKhon = new JButton("ทุกคน");
		btnThukKhon.setFocusPainted(false);
		btnThukKhon.setFont(new Font("Tahoma", Font.PLAIN, 12));
		btnThukKhon.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				JLabel msg = new JLabel("ทุกคน is a word for 'Everyone'");
				msg.setFont(new Font("Tahoma", Font.PLAIN, 12));
				jop.showMessageDialog(contentPane, msg,
						"You just click ทุกคน", jop.INFORMATION_MESSAGE);
			}
		});
		contentPane.add(btnThukKhon);

		JButton btnIbik = new JButton("IBIK");
		btnIbik.setFocusPainted(false);
		btnIbik.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				jop.showMessageDialog(contentPane,
						"IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'",
						"You just click IBIK", jop.INFORMATION_MESSAGE);
			}
		});
		contentPane.add(btnIbik);
	}

}
