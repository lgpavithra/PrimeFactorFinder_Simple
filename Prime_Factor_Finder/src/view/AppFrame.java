package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.IllegalPathStateException;
import java.security.PrivateKey;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.text.NumberFormatter;

import model.Fac;

public class AppFrame extends JFrame {

	private JPanel panel;
	private JFormattedTextField inputNumber;
	private JButton findButton;
	public String factorString;
	private JPanel innerPanel2;

	public AppFrame() {
		this.setTitle("Prime Factor Finder");
		this.setResizable(false);		
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);

		initComponents();
		this.pack();
	}

	private void initComponents() {

		// Defining Colors
		Color lightBlue = new Color(0x8ecae6);
		Color midBlue = new Color(0x219ebc);
		Color darkBule = new Color(0x023047);
		Color yeloOrange = new Color(0xffb703);
		Color orange = new Color(0xfb8500);

		// Main panel
		panel = new JPanel();
		panel.setBackground(lightBlue);
		panel.setLayout(null);
		panel.setPreferredSize(new Dimension(500, 600));

		// Panel which contains input field
		JPanel innerPanel1 = new JPanel();
		innerPanel1.setBounds(0, 30, 500, 80);
		innerPanel1.setOpaque(false);

		NumberFormat format = NumberFormat.getIntegerInstance();// Constraints for JFormattedTextField
		inputNumber = new JFormattedTextField(format);
		inputNumber.setForeground(midBlue);
		inputNumber.setBorder(new EmptyBorder(0, 5, 0, 5));
		inputNumber.setPreferredSize(new Dimension(300, 40));// This is necessary because Frame uses "pack()" method
		inputNumber.setFont(new Font("Arial", Font.BOLD, 18));
		innerPanel1.add(inputNumber);

		findButton = new JButton();
		findButton.addActionListener(event -> {
			// Action Listener of the Find button
			
			if (inputNumber.getValue() == null || inputNumber.getText().isBlank()) {
				//Validate input value
				JOptionPane.showMessageDialog(this, "Please enter a valid integer", "Warning",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			Fac fac = new Fac();
			List<Integer> factList = fac.getPrimeFactors(((Number) inputNumber.getValue()).intValue());

			for (int numb : factList) {
				if (factorString == null || factorString.isBlank()) {
					factorString = String.valueOf(numb);
				} else {
					factorString += " \u00D7 " + numb;
				}
				this.repaint();
			}
		});
		findButton.setText("Find");
		findButton.setPreferredSize(new Dimension(80, 40));
		findButton.setBackground(yeloOrange);
		UIManager.put("Button.select", orange);
		findButton.setForeground(Color.white);
		findButton.setFont(new Font("Arial", Font.BOLD, 18));		

		innerPanel1.add(findButton);
		this.add(innerPanel1);

		innerPanel2 = new JPanel() {
			@Override
			public void paint(Graphics g) {
				super.paint(g);

				// Rounded outline
				Font font = new Font("Poppins", Font.PLAIN, 28);
				g.setFont(font);
				g.setColor(midBlue);
				g.drawRoundRect(10, 10, 480, 380, 20, 20);
				g.setColor(darkBule);

				// Bounds for texts
				int leftBound = 20;
				int rightBound = 480;
				int center = 250;
				int maxWidth = 460;

				if (factorString == null || factorString.isBlank())
					return;

				FontMetrics met = g.getFontMetrics(font);

				String printingText = "";
				int printedLines = 0;
				
				for (int i = 0; i < factorString.length(); i++) {
					printingText += String.valueOf(factorString.charAt(i));
					int fontW = met.stringWidth(printingText);

					if ((maxWidth - fontW) < 10 || i + 1 == factorString.length()) {
						int x = (this.getWidth() - met.stringWidth(printingText)) / 2;
						g.drawString(printingText, x, (printedLines * 50) + 50);
						printedLines++;
						printingText = "";
					}

				}

				factorString = "";

			}

		};
		innerPanel2.setBounds(0, 120, 500, 400);
		innerPanel2.setOpaque(false);
		this.add(innerPanel2);

		this.add(panel);

	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			new AppFrame().setVisible(true);
		});
	}
}
