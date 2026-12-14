package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class Latihan05 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField npmField;
	private JTextField namaField;
	private ButtonGroup nilaiGroup;
	private JRadioButton[] nilaiButtons;
	private DefaultTableModel model;
	private JTable table;
	JOptionPane jop = new JOptionPane();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Latihan05 frame = new Latihan05();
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
	public Latihan05() {
		setTitle("Latihan 05");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 780, 480);
		setLocationRelativeTo(null);

		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu fileMenu = new JMenu("File");
		menuBar.add(fileMenu);

		JMenuItem newItem = new JMenuItem("New");
		newItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				clearFields();
			}
		});
		fileMenu.add(newItem);

		JMenuItem saveItem = new JMenuItem("Save");
		saveItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				saveData();
			}
		});
		fileMenu.add(saveItem);

		JMenuItem exitItem = new JMenuItem("Exit");
		exitItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				System.exit(0);
			}
		});
		fileMenu.add(exitItem);

		JMenu editMenu = new JMenu("Edit");
		menuBar.add(editMenu);

		JMenu helpMenu = new JMenu("Help");
		menuBar.add(helpMenu);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		contentPane.setLayout(new BorderLayout(10, 10));
		setContentPane(contentPane);

		JLabel lblHeader = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
		lblHeader.setFont(new Font("Tahoma", Font.BOLD, 16));
		contentPane.add(lblHeader, BorderLayout.NORTH);

		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(null);
		contentPane.add(mainPanel, BorderLayout.CENTER);

		JPanel formPanel = new JPanel();
		formPanel.setBorder(new TitledBorder("Form Mahasiswa"));
		formPanel.setBounds(0, 0, 320, 360);
		formPanel.setLayout(null);
		mainPanel.add(formPanel);

		JLabel lblNpm = new JLabel("NPM");
		lblNpm.setBounds(20, 35, 80, 20);
		formPanel.add(lblNpm);

		npmField = new JTextField();
		npmField.setBounds(20, 60, 275, 28);
		formPanel.add(npmField);

		JLabel lblNama = new JLabel("Nama");
		lblNama.setBounds(20, 105, 80, 20);
		formPanel.add(lblNama);

		namaField = new JTextField();
		namaField.setBounds(20, 130, 275, 28);
		formPanel.add(namaField);

		JLabel lblNilai = new JLabel("Nilai");
		lblNilai.setBounds(20, 175, 80, 20);
		formPanel.add(lblNilai);

		String[] hurufNilai = { "A", "B", "C", "D", "E", "F" };
		nilaiButtons = new JRadioButton[hurufNilai.length];
		nilaiGroup = new ButtonGroup();
		for (int i = 0; i < hurufNilai.length; i++) {
			nilaiButtons[i] = new JRadioButton(hurufNilai[i]);
			nilaiButtons[i].setBounds(20 + (i * 45), 202, 42, 24);
			nilaiGroup.add(nilaiButtons[i]);
			formPanel.add(nilaiButtons[i]);
		}

		JButton btnSave = new JButton("Save");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				saveData();
			}
		});
		btnSave.setBounds(20, 260, 82, 32);
		formPanel.add(btnSave);

		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				deleteData();
			}
		});
		btnDelete.setBounds(116, 260, 82, 32);
		formPanel.add(btnDelete);

		JButton btnClear = new JButton("Clear");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				clearFields();
			}
		});
		btnClear.setBounds(212, 260, 82, 32);
		formPanel.add(btnClear);

		String[] columns = { "NPM", "Nama", "Nilai" };
		Object[][] initialData = {
				{ "212310018", "FATHURAHMAN AL FARIDZI", "B" },
				{ "212310019", "MUHAMMAD RAFI ZUHAIR ARTA", "C" },
				{ "212310020", "MUHAMAD SUBHAN RIZKI AFIA", "A" }
		};
		model = new DefaultTableModel(initialData, columns);

		table = new JTable(model);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(335, 8, 410, 352);
		scrollPane.setBackground(Color.WHITE);
		mainPanel.add(scrollPane);
	}

	private void saveData() {
		String npm = npmField.getText().trim();
		String nama = namaField.getText().trim();
		String nilai = "";
		for (int i = 0; i < nilaiButtons.length; i++) {
			if (nilaiButtons[i].isSelected()) {
				nilai = nilaiButtons[i].getText();
				break;
			}
		}

		if (npm.isEmpty() || nama.isEmpty() || nilai.isEmpty()) {
			jop.showMessageDialog(contentPane, "NPM, Nama, dan Nilai harus diisi!", "Peringatan",
					jop.WARNING_MESSAGE);
			return;
		}

		model.addRow(new Object[] { npm, nama, nilai });
		clearFields();
		jop.showMessageDialog(contentPane, "Data berhasil disimpan", "Informasi", jop.INFORMATION_MESSAGE);
	}

	private void deleteData() {
		int selectedRow = table.getSelectedRow();
		if (selectedRow == -1) {
			jop.showMessageDialog(contentPane, "Pilih baris yang ingin dihapus!", "Peringatan",
					jop.WARNING_MESSAGE);
			return;
		}
		model.removeRow(selectedRow);
		jop.showMessageDialog(contentPane, "Data berhasil dihapus", "Informasi", jop.INFORMATION_MESSAGE);
	}

	private void clearFields() {
		npmField.setText("");
		namaField.setText("");
		nilaiGroup.clearSelection();
	}
}
