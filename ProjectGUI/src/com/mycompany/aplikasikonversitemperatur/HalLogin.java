package com.mycompany.aplikasikonversitemperatur;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class HalLogin implements ActionListener {
    HashMap<String,String> userLogin = new HashMap<String, String>();
    JFrame fr =new JFrame();
    JLabel userLabel = new JLabel("Nama User:");    
    JLabel passwordLabel = new JLabel("Password:");
    JTextField userName = new JTextField();
    JPasswordField userPassword = new JPasswordField();
    JButton btnLogin = new JButton("Login");
    JButton btnReset = new JButton("Reset");
    JLabel message = new JLabel();
    
    HalLogin(HashMap<String, String> userData){
       userLogin = userData;
       
       fr.setLayout(null);
       fr.setSize(400,300);
       fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       fr.setVisible(true);

       userLabel.setBounds(50,100,90,25);       fr.add(userLabel);
       userName.setBounds(150,100,120,25);      fr.add(userName);
       passwordLabel.setBounds(50,130,90,25);   fr.add(passwordLabel);
       userPassword.setBounds(150,130,120,25);  fr.add(userPassword);
       
//       userName.setText("bagong"); //biar cepat login
//       userPassword.setText("b4g0ng"); //biar ga perlu ngetik password
       
       btnLogin.setBounds(120,200,80,25);       fr.add(btnLogin);
       btnLogin.setFocusable(false);
       btnLogin.addActionListener(this);
       btnReset.setBounds(200,200,80,25);       fr.add(btnReset);
       btnReset.setFocusable(false);
       btnReset.addActionListener(this);
       message.setBounds(20,25,250,30);         fr.add(message);
       message.setForeground(Color.GREEN);
       message.setFont(new Font(null, Font.PLAIN, 15));
    }

	@Override
	public void actionPerformed(ActionEvent e) {
		String sUserName = userName.getText();
		String sPassword = String.valueOf(userPassword.getPassword()); 

		if(e.getSource()==btnReset){
			userName.setText("");
			userPassword.setText("");
			message.setText("");
		}

		if (e.getSource()==btnLogin){
			if(userLogin.containsKey(sUserName)){
			//cek kesesuaian username dan passowrd
				if (userLogin.get(sUserName).equals(sPassword)){
					message.setText("Login Sukses...");
					message.setForeground(new Color(0,200,100));
					KonversiTemperatur myApp = new KonversiTemperatur(sUserName);
					fr.dispose();
				} 
				else {
					message.setText("Password tidak sesuai");
					message.setForeground(Color.red);                  
				}  
			} 			  
		} 
		else {
			message.setText("User Name tidak ada");
			message.setForeground(Color.red);
		} 		
	}
}
