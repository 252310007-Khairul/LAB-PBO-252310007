package com.ibik.pbo.Pembelajaran;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class KeyGame extends JFrame implements KeyListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblObjek;
	private ImageIcon iconKanan;
	private ImageIcon iconKiri;
	private boolean pakaiKanan = true;
	private int posX = 200;
	private int posY = 80;
	private int step = 15;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					KeyGame frame = new KeyGame();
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
	public KeyGame() {
		setTitle("Contoh Key Listener");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 260);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBackground(Color.BLUE);
		contentPane.setLayout(null);
		setContentPane(contentPane);

		iconKanan = loadIcon("images/objek_kanan.png");
		iconKiri = loadIcon("images/objek_kiri.png");

		lblObjek = new JLabel(iconKanan);
		lblObjek.setBounds(posX, posY, 64, 48);
		contentPane.add(lblObjek);

		addKeyListener(this);
		setFocusable(true);
	}

	private ImageIcon loadIcon(String resourcePath) {
		URL url = KeyGame.class.getClassLoader().getResource(resourcePath);
		if (url != null) {
			return new ImageIcon(url);
		}
		return new ImageIcon("src/main/resources/" + resourcePath);
	}

	private void gantiGambar() {
		pakaiKanan = !pakaiKanan;
		lblObjek.setIcon(pakaiKanan ? iconKanan : iconKiri);
	}

	@Override
	public void keyPressed(KeyEvent e) {
		int keyCode = e.getKeyCode();
		int maxW = contentPane.getWidth() - lblObjek.getWidth();
		int maxH = contentPane.getHeight() - lblObjek.getHeight();
		boolean kenaUjung = false;

		if (keyCode == KeyEvent.VK_A || keyCode == KeyEvent.VK_LEFT) {
			posX -= step;
			if (posX <= 0) {
				posX = 0;
				kenaUjung = true;
			}
		} else if (keyCode == KeyEvent.VK_D || keyCode == KeyEvent.VK_RIGHT) {
			posX += step;
			if (posX >= maxW) {
				posX = maxW;
				kenaUjung = true;
			}
		} else if (keyCode == KeyEvent.VK_W || keyCode == KeyEvent.VK_UP) {
			posY -= step;
			if (posY <= 0) {
				posY = 0;
				kenaUjung = true;
			}
		} else if (keyCode == KeyEvent.VK_S || keyCode == KeyEvent.VK_DOWN) {
			posY += step;
			if (posY >= maxH) {
				posY = maxH;
				kenaUjung = true;
			}
		}

		lblObjek.setLocation(posX, posY);
		if (kenaUjung) {
			gantiGambar();
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {
	}

	@Override
	public void keyReleased(KeyEvent e) {
	}
}
