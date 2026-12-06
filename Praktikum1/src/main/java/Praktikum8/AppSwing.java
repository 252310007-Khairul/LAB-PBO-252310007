package Praktikum8;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.WindowConstants;

public class AppSwing {
	AppSwing() {
		JFrame frame = new JFrame();
		
		frame.setSize(800, 600);
		frame.setTitle("Pembelajaran PBO");
		
//		frame.pack();
		frame.setLocationRelativeTo(null);
		
//		JLabel labelNama = new JLabel();
		
		SetResizable(false);
		GenerateUI(frame);
		
		frame.setVisible(true);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	}
	
	private void SetResizable(boolean b) {
		// TODO Auto-generated method stub
		
	}

	public static void main(String[] args) {
		new AppSwing();
	}
	
	private void GenerateUI(JFrame frame) {
		JButton button1 = new JButton("Button 1");
		JButton button2 = new JButton("Button 2");
		JButton button3 = new JButton("Button 3");
		JButton button4 = new JButton("Button 4");

		
		frame.setLayout(new FlowLayout());
		
		frame.add(button1);
		frame.add(button2);
		frame.add(button3);
		frame.add(button4);

	}
	
}
