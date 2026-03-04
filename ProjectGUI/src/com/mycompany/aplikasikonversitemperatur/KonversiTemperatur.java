package com.mycompany.aplikasikonversitemperatur;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.SwingConstants;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class KonversiTemperatur implements ChangeListener {
    JFrame fr = new JFrame("Aplikasi Konversi Temperatur");
    JLabel labelWelcome = new JLabel("Hello: ");
    JLabel lblCel = new JLabel("°C");
    JLabel lblFah = new JLabel("°F");
    JLabel lblRea = new JLabel("°R");
    JLabel labelTerimakasih = new JLabel("Siti Nisrina Salsabila");
    JSlider sliderCel = new JSlider(0,100);
    JSlider sliderFah = new JSlider(32, 212);
    JSlider sliderRea = new JSlider(0, 80);
    
    KonversiTemperatur(String user){
        fr.setSize(400,600);
        fr.setLayout(null);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        labelWelcome.setText("Hello:"+user);
        labelWelcome.setBounds(300,5,100,25);
        labelWelcome.setForeground(Color.blue);
        fr.add(labelWelcome);
        
        labelTerimakasih.setBounds(100,300,300,50);
        labelTerimakasih.setBackground(Color.black);
        labelTerimakasih.setForeground(new Color(65,80,150));
        labelTerimakasih.setFont(new Font("Freestyle Script",Font.BOLD,60));
        fr.add(labelTerimakasih);
        
//      JSlider sliderCel = new JSlider(0,100);
        //CELCIUS
        sliderCel.setBounds(15,15,50,500);
        sliderCel.setOrientation(SwingConstants.VERTICAL);
        sliderCel.setPreferredSize(new Dimension(400,200));
        sliderCel.setPaintTicks(true);
        sliderCel.setMinorTickSpacing(5);
        sliderCel.setMajorTickSpacing(25);
        sliderCel.setPaintLabels(true);
		sliderCel.addChangeListener(
			new ChangeListener() {
				public void stateChanged(ChangeEvent ce) {
					int nilaiCelcius = sliderCel.getValue();
					lblCel.setText(nilaiCelcius + " °C");	
					//untuk sekalian ubah slidernya Fahrenheit
					int nilaiFahrenheit = (int)cel_fah(nilaiCelcius);
					sliderFah.setValue(nilaiFahrenheit);
					//untuk sekalian ubah slidernya Reamur
					int nilaiReamur = (int) cel_rea(nilaiCelcius);
					sliderRea.setValue(nilaiReamur);
				}
			}); 
        
        lblCel.setBounds(15,520,50,30);
        lblCel.setText(sliderCel.getValue()+" °C");
        fr.add(sliderCel);
        fr.add(lblCel);
        
        
        //FAHRENHEIT
        sliderFah.setBounds(100,15,60,500);
        sliderFah.setOrientation(SwingConstants.VERTICAL);
        sliderFah.setPreferredSize(new Dimension(400,200));
        sliderFah.setPaintTicks(true);
        sliderFah.setMinorTickSpacing(5);
        sliderFah.setMajorTickSpacing(25);
        sliderFah.setPaintLabels(true);
		sliderFah.addChangeListener(
				new ChangeListener() {
					public void stateChanged(ChangeEvent ce) {
						int nilaiFahrenheit = sliderFah.getValue();
						lblFah.setText(nilaiFahrenheit + " °F");
						//untuk sekalian ubah slidernya Celcius
						int nilaiCelcius = (int)fah_cel(nilaiFahrenheit);
						sliderCel.setValue(nilaiCelcius);						
					}
				}); 
        
        lblFah.setBounds(95,520,70,30);
        lblFah.setText(sliderFah.getValue()+" °F");
        fr.add(sliderFah);
        fr.add(lblFah);
        
        //REAMUR
        sliderRea.setBounds(180, 15, 50, 500);
        sliderRea.setOrientation(SwingConstants.VERTICAL);
        sliderRea.setPreferredSize(new Dimension(400,200));
        sliderRea.setPaintTicks(true);
        sliderRea.setMinorTickSpacing(5);
        sliderRea.setMajorTickSpacing(25);
        sliderRea.setPaintLabels(true);
        sliderRea.addChangeListener(
				new ChangeListener() {
					public void stateChanged(ChangeEvent ce) {
						int nilaiReamur = sliderRea.getValue();
						lblRea.setText(nilaiReamur + " °R");
						//untuk sekalian ubah slidernya Celcius
						int nilaiCelcius = (int)rea_cel(nilaiReamur);
						sliderCel.setValue(nilaiCelcius);						
					}
				}); 
        
        lblRea.setBounds(175, 520, 50, 30);
        lblRea.setText(sliderRea.getValue() + " °R");
        fr.add(sliderRea);
        fr.add(lblRea);
                
    }

	public static double cel_fah(double suhu) {
		return suhu * (9.0/5) + 32;
	}
	
	public static double cel_rea(double suhu) {
		return (4.0/5) * suhu;
	}

	public static double cel_kelv(double suhu) {
		return suhu + 273;
	}
	
	public static double fah_cel(double suhu) {
		return (5.0/9) * (suhu - 32);
	}
	
	public static double rea_cel(double suhu) {
		return (5.0/4) * suhu;
	}
		
	
	@Override
	public void stateChanged(ChangeEvent e) {
//		lblCel.setText(sliderCel.getValue()+" °C");		
	}
}
