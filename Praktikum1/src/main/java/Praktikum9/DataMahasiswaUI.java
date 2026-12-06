package Praktikum9;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.BorderLayout;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.BoxLayout;
import javax.swing.SwingConstants;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;

public class DataMahasiswaUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JTextField inputNamaField;
	private JTextField inputNpmField;
	private JTextField inputKelasField;
	private DefaultTableModel model;
	JOptionPane jop = new JOptionPane();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DataMahasiswaUI frame = new DataMahasiswaUI();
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
	public DataMahasiswaUI() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu fileMenu = new JMenu("File");
		menuBar.add(fileMenu);
		
		JMenuItem openFileMenu = new JMenuItem("Open");
		fileMenu.add(openFileMenu);
		
		JMenuItem closeFileMenu = new JMenuItem("Save");
		fileMenu.add(closeFileMenu);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		contentPane.add(panel, BorderLayout.WEST);
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		
		JButton addButton = new JButton("Add");
		addButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				addData();
			}
		});
		
		JLabel namaField = new JLabel("Nama");
		panel.add(namaField);
		
		inputNamaField = new JTextField();
		panel.add(inputNamaField);
		inputNamaField.setColumns(10);
		inputNamaField.setMaximumSize(new Dimension(240, 20));
		
		JLabel npmField = new JLabel("NPM");
		panel.add(npmField);
		
		inputNpmField = new JTextField();
		inputNpmField.setMaximumSize(new Dimension(240, 20));
		inputNpmField.setColumns(10);
		panel.add(inputNpmField);
		
		JLabel kelasField = new JLabel("Kelas");
		panel.add(kelasField);
		
		inputKelasField = new JTextField();
		inputKelasField.setMaximumSize(new Dimension(240, 20));
		inputKelasField.setColumns(10);
		panel.add(inputKelasField);
		panel.add(addButton);
		
		JButton deleteButton = new JButton("Delete");
		deleteButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				deleteRow();
			}
		});
		panel.add(deleteButton);
		
		JButton resetButton = new JButton("Reset");
		resetButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				clearData();
			}
		});
		panel.add(resetButton);	
		
		String[] columns = {
				"Nama",
				"NPM",
				"Kelas"
			};
			
		model = new DefaultTableModel(columns, 0);
		
		JScrollPane scrollPane = new JScrollPane();
		contentPane.add(scrollPane, BorderLayout.CENTER);
		
		table = new JTable(model);
		scrollPane.setViewportView(table);
		
		
	}
	
	private void addData() {
		if (
				inputNamaField.getText().trim().isEmpty() || 
				inputKelasField.getText().trim().isEmpty() || 
				inputNpmField.getText().trim().isEmpty()
			) {
			jop.showMessageDialog(contentPane, "Please fill in all the fields.");
			return;
		}
		model.addRow(new Object[] {
			inputNamaField.getText(),
			inputNpmField.getText(),
			inputKelasField.getText()
		});
		clearFields();
		jop.showMessageDialog(contentPane, "Data successfully added");
	}
	
	private void clearData() {
		model.setRowCount(0);
		jop.showMessageDialog(contentPane, "Data successfully cleared");
	}
	
	private void deleteRow() {
		int selectedRow = table.getSelectedRow();

		if (selectedRow == -1) {
		    jop.showMessageDialog(contentPane, "Cannot delete non-existent");
		    return;
		}
		model.removeRow(selectedRow);
		jop.showMessageDialog(contentPane, "Table row successfully deleted");
	}
	
	private void clearFields() {
		inputNamaField.setText("");
		inputNpmField.setText("");
		inputKelasField.setText("");
	}

}
