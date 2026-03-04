package com.ProjectBilanganFibonacci;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUI extends JFrame  {
	private JTextField inputField;
	private final JButton submitButton;
	private JTextArea resultArea;
	private int fibArray[];
	final int MAX_BARIS_FIB  = 40;
		
	public GUI() {
		fibArray = FibonacciCalculation.fibonacciFunction(MAX_BARIS_FIB);
		setTitle("Deret Fibonacci");
		setSize(500, 300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //!!!
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BorderLayout());		
		JPanel inputPanel = new JPanel();
		inputPanel.setLayout(new FlowLayout());
		JLabel inputLabel = new JLabel("Masukkan angka:");
		inputField = new JTextField(5);
		inputPanel.add(inputLabel);
		inputPanel.add(inputField);
		submitButton = new JButton("Search");
		submitButton.addActionListener((ActionEvent e) -> {
		try {
			int input = Integer.parseInt(inputField.getText());
			int index = FibonacciCalculation.searchingBinary(fibArray, input);
			FibonacciCalculation.checkInput(input);
			if(index != -1) {
				resultArea.setText("Angka " + input + " berada pada urutan ke " + index);
			}
			else {
				resultArea.setText("Angka " + input + " tidak ditemukan");
			}
		} 
		catch(LengthException ex) {
			resultArea.setText(ex.getMessage());
		}
		catch(NumbersCantBeTheSameException ex) {
			resultArea.setText(ex.getMessage());
		}
		});
		resultArea = new JTextArea(10, 30); 
		resultArea.setEditable(false);
		mainPanel.add(inputPanel, BorderLayout.NORTH);
		mainPanel.add(resultArea, BorderLayout.CENTER);
		mainPanel.add(submitButton, BorderLayout.SOUTH);
		add(mainPanel);
		setVisible(true);
	}
	
			
	public static void main(String[] args) {
		SwingUtilities.invokeLater(GUI::new);
	}
}
