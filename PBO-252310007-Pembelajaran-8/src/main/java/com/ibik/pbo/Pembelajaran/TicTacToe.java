package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class TicTacToe extends JFrame implements MouseListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblScore;
	private JLabel[][] board = new JLabel[3][3];
	private boolean turnX = true;
	private int scoreX = 0;
	private int scoreO = 0;
	JOptionPane jop = new JOptionPane();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TicTacToe frame = new TicTacToe();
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
	public TicTacToe() {
		setTitle("Tic Tac Toe");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 320, 350);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(5, 5));
		setContentPane(contentPane);

		lblScore = new JLabel("Score X:0  O:0", SwingConstants.CENTER);
		lblScore.setFont(new Font("Tahoma", Font.BOLD, 13));
		contentPane.add(lblScore, BorderLayout.NORTH);

		JPanel gridPanel = new JPanel();
		gridPanel.setLayout(new GridLayout(3, 3, 2, 2));
		contentPane.add(gridPanel, BorderLayout.CENTER);

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				board[i][j] = new JLabel("", SwingConstants.CENTER);
				board[i][j].setOpaque(true);
				board[i][j].setBackground(Color.WHITE);
				board[i][j].setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
				board[i][j].setFont(new Font("Tahoma", Font.BOLD, 24));
				board[i][j].addMouseListener(this);
				gridPanel.add(board[i][j]);
			}
		}
	}

	private void checkBoard() {
		String winner = null;
		for (int i = 0; i < 3; i++) {
			if (!board[i][0].getText().isEmpty()
					&& board[i][0].getText().equals(board[i][1].getText())
					&& board[i][1].getText().equals(board[i][2].getText())) {
				winner = board[i][0].getText();
			}
			if (!board[0][i].getText().isEmpty()
					&& board[0][i].getText().equals(board[1][i].getText())
					&& board[1][i].getText().equals(board[2][i].getText())) {
				winner = board[0][i].getText();
			}
		}
		if (!board[0][0].getText().isEmpty()
				&& board[0][0].getText().equals(board[1][1].getText())
				&& board[1][1].getText().equals(board[2][2].getText())) {
			winner = board[0][0].getText();
		}
		if (!board[0][2].getText().isEmpty()
				&& board[0][2].getText().equals(board[1][1].getText())
				&& board[1][1].getText().equals(board[2][0].getText())) {
			winner = board[0][2].getText();
		}

		if (winner != null) {
			if (winner.equals("X")) {
				scoreX++;
			} else {
				scoreO++;
			}
			lblScore.setText("Score X:" + scoreX + "  O:" + scoreO);
			jop.showMessageDialog(contentPane, winner + " got point 1", "Message", jop.INFORMATION_MESSAGE);
			resetBoard();
			return;
		}

		boolean full = true;
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (board[i][j].getText().isEmpty()) {
					full = false;
					break;
				}
			}
		}
		if (full) {
			jop.showMessageDialog(contentPane, "Draw!", "Message", jop.INFORMATION_MESSAGE);
			resetBoard();
		}
	}

	private void resetBoard() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				board[i][j].setText("");
			}
		}
		turnX = true;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		JLabel clicked = (JLabel) e.getSource();
		if (clicked.getText().isEmpty()) {
			clicked.setText(turnX ? "X" : "O");
			turnX = !turnX;
			checkBoard();
		}
	}

	@Override
	public void mousePressed(MouseEvent e) {
	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}
}
