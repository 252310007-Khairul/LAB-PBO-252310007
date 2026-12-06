package Quiz2;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class BatuGuntingKertas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblSkorPlayer;
	private JLabel lblSkorComputer;
	private JLabel lblPilihanPlayer;
	private JLabel lblPilihanComputer;
	private int skorPlayer = 0;
	private int skorComputer = 0;
	JOptionPane jop = new JOptionPane();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BatuGuntingKertas frame = new BatuGuntingKertas();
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
	public BatuGuntingKertas() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 320);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblSkorTitle = new JLabel("SKOR");
		lblSkorTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lblSkorTitle.setBounds(200, 15, 100, 20);
		contentPane.add(lblSkorTitle);

		lblSkorPlayer = new JLabel("0");
		lblSkorPlayer.setHorizontalAlignment(SwingConstants.CENTER);
		lblSkorPlayer.setBounds(175, 42, 40, 20);
		contentPane.add(lblSkorPlayer);

		JLabel lblDash = new JLabel("-");
		lblDash.setHorizontalAlignment(SwingConstants.CENTER);
		lblDash.setBounds(230, 42, 40, 20);
		contentPane.add(lblDash);

		lblSkorComputer = new JLabel("0");
		lblSkorComputer.setHorizontalAlignment(SwingConstants.CENTER);
		lblSkorComputer.setBounds(285, 42, 40, 20);
		contentPane.add(lblSkorComputer);

		JLabel lblPlayer = new JLabel("PLAYER");
		lblPlayer.setBounds(35, 70, 100, 20);
		contentPane.add(lblPlayer);

		JLabel lblComputer = new JLabel("COMPUTER");
		lblComputer.setHorizontalAlignment(SwingConstants.RIGHT);
		lblComputer.setBounds(365, 70, 100, 20);
		contentPane.add(lblComputer);

		JButton btnBatu = new JButton("BATU");
		btnBatu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				mainGame("batu");
			}
		});
		btnBatu.setBounds(30, 100, 100, 26);
		contentPane.add(btnBatu);

		JButton btnGunting = new JButton("GUNTING");
		btnGunting.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				mainGame("gunting");
			}
		});
		btnGunting.setBounds(30, 160, 100, 26);
		contentPane.add(btnGunting);

		JButton btnKertas = new JButton("KERTAS");
		btnKertas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				mainGame("kertas");
			}
		});
		btnKertas.setBounds(30, 220, 100, 26);
		contentPane.add(btnKertas);

		lblPilihanPlayer = new JLabel("");
		lblPilihanPlayer.setBounds(155, 163, 80, 20);
		contentPane.add(lblPilihanPlayer);

		lblPilihanComputer = new JLabel("");
		lblPilihanComputer.setHorizontalAlignment(SwingConstants.CENTER);
		lblPilihanComputer.setBounds(305, 163, 80, 20);
		contentPane.add(lblPilihanComputer);
	}

	private void mainGame(String pilihanPlayer) {
		String[] opsi = { "batu", "gunting", "kertas" };
		int randomIndex = (int) (Math.random() * opsi.length);
		String pilihanComputer = opsi[randomIndex];

		String hasil;
		if (pilihanPlayer.equals(pilihanComputer)) {
			hasil = "DRAW";
		} else if ((pilihanPlayer.equals("batu") && pilihanComputer.equals("gunting"))
				|| (pilihanPlayer.equals("gunting") && pilihanComputer.equals("kertas"))
				|| (pilihanPlayer.equals("kertas") && pilihanComputer.equals("batu"))) {
			skorPlayer++;
			hasil = "PLAYER WINS";
		} else {
			skorComputer++;
			hasil = "COMPUTER WINS";
		}

		jop.showMessageDialog(contentPane, hasil);

		lblPilihanPlayer.setText(pilihanPlayer);
		lblPilihanComputer.setText(pilihanComputer);
		lblSkorPlayer.setText(String.valueOf(skorPlayer));
		lblSkorComputer.setText(String.valueOf(skorComputer));
	}
}
