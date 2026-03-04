package com.AplikasiKalkulatorKompleks;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class GUI extends JFrame {
    private final JPanel mainPanel;
    private int inpZ1_Re;
    private int inpZ2_Re;
    private int inpZ1_Im;
    private int inpZ2_Im;
    
    private void parseInputToVariable(JTextField z1Re, JTextField z1Im, JTextField z2Re, JTextField z2Im) {
        inpZ1_Re = Integer.parseInt(z1Re.getText());		
        inpZ1_Im = Integer.parseInt(z1Im.getText());		
        inpZ2_Re = Integer.parseInt(z2Re.getText());		
        inpZ2_Im = Integer.parseInt(z2Im.getText());		
    }
    

    public GUI() {		
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainPanel = new JPanel();
        setTitle("Calculator complex");
        setSize(500, 500);

        JPanel upPanel = new JPanel();
        upPanel.setBorder(BorderFactory.createTitledBorder("Input"));
        upPanel.setBackground(Color.pink);
        upPanel.setPreferredSize(new Dimension(450, 200)); //untuk ukuran up panel dalam main panel

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setPreferredSize(new Dimension(300, 150)); //untuk ukuran input panel dalam up panel

        JLabel z1 = new JLabel("Z1: ");
        JLabel z2 = new JLabel("Z2: ");
        JLabel hasil = new JLabel("Hasil: ");
        JLabel op1 = new JLabel(" + ");
        JLabel op2 = new JLabel(" + ");
        JLabel i1 = new JLabel("i ");
        JLabel i2 = new JLabel("i ");
        JTextField inputZ1_Re = new JTextField(8);
        JTextField inputZ2_Re = new JTextField(8);
        JTextField inputZ1_Im = new JTextField(8);
        JTextField inputZ2_Im = new JTextField(8);
        JTextField result = new JTextField(20);

        JPanel panelZ1 = new JPanel();
        panelZ1.add(z1);
        panelZ1.add(inputZ1_Re);
        panelZ1.add(op1);
        panelZ1.add(inputZ1_Im);
        panelZ1.add(i1);

        JPanel panelZ2 = new JPanel();
        panelZ2.add(z2);
        panelZ2.add(inputZ2_Re);
        panelZ2.add(op2);		
        panelZ2.add(inputZ2_Im);
        panelZ2.add(i2);

        JPanel panelZ3 = new JPanel();
        panelZ3.add(hasil);
        panelZ3.add(result);

        inputPanel.add(panelZ1);
        inputPanel.add(panelZ2);
        inputPanel.add(panelZ3);

        upPanel.add(inputPanel);


        JPanel downPanel = new JPanel();
        downPanel.setBorder(BorderFactory.createTitledBorder("Operator"));
        downPanel.setBackground(Color.LIGHT_GRAY);
        downPanel.setPreferredSize(new Dimension(450, 250)); //untuk ukuran down panel dalam main panel

        JPanel operatePanel = new JPanel();
        operatePanel.setLayout(new GridLayout(4, 3)); // untuk membuat button menjadi 4 baris dan 3 kolom
        operatePanel.setPreferredSize(new Dimension(400, 200)); //untuk ukuran operation panel dalam down panel

        JButton tambah = new JButton(" + ");
        tambah.addActionListener((ActionEvent e) -> {
                try {
                    if (inputZ1_Re.getText().isEmpty() || inputZ1_Im.getText().isEmpty() || inputZ2_Re.getText().isEmpty() || inputZ2_Im.getText().isEmpty()) {
                        result.setText("Input harus diisi semua");
                    } 
                    else {
                    	parseInputToVariable(inputZ1_Re, inputZ1_Im, inputZ2_Re, inputZ2_Im);
                       	result.setText(Kalkulasi.penjumlahan(inpZ1_Re, inpZ2_Re, inpZ1_Im, inpZ2_Im));
                    }
                }
                catch(Exception ex) {
               		result.setText(ex.getMessage());
                }
        });

        JButton kurang = new JButton(" - ");	
        kurang.addActionListener((ActionEvent e) -> {
                try {
                    if (inputZ1_Re.getText().isEmpty() || inputZ1_Im.getText().isEmpty() || inputZ2_Re.getText().isEmpty() || inputZ2_Im.getText().isEmpty()) {
                        result.setText("Input harus diisi semua");
                    } 
                    else {
                    	parseInputToVariable(inputZ1_Re, inputZ1_Im, inputZ2_Re, inputZ2_Im);
                        result.setText(Kalkulasi.pengurangan(inpZ1_Re, inpZ2_Re, inpZ1_Im, inpZ2_Im));
                    }
                }
                catch(Exception ex) {
                    result.setText(ex.getMessage());
                }
        });

        JButton kali = new JButton(" x ");
        kali.addActionListener((ActionEvent e) -> {
                try {
                    if (inputZ1_Re.getText().isEmpty() || inputZ1_Im.getText().isEmpty() || inputZ2_Re.getText().isEmpty() || inputZ2_Im.getText().isEmpty()) {
                        result.setText("Input harus diisi semua");
                    } 
                    else {
                    	parseInputToVariable(inputZ1_Re, inputZ1_Im, inputZ2_Re, inputZ2_Im);
                        result.setText(Kalkulasi.perkalian(inpZ1_Re, inpZ2_Re, inpZ1_Im, inpZ2_Im));
                    }
                }
                catch(Exception ex) {
                        result.setText(ex.getMessage());
                }
        });

        JButton bagi = new JButton(" ÷ ");
        bagi.addActionListener((ActionEvent e) -> {
                try {
                    if (inputZ1_Re.getText().isEmpty() || inputZ1_Im.getText().isEmpty() || inputZ2_Re.getText().isEmpty() || inputZ2_Im.getText().isEmpty()) {
                        result.setText("Input harus diisi semua");
                    } 
                    else {
                    	parseInputToVariable(inputZ1_Re, inputZ1_Im, inputZ2_Re, inputZ2_Im);
                        result.setText(Kalkulasi.pembagian(inpZ1_Re, inpZ2_Re, inpZ1_Im, inpZ2_Im));
                    }
                }
                catch(Exception ex) {
                    result.setText(ex.getMessage());
                }
        });

        JButton kuadrat = new JButton(" x² ");
        kuadrat.addActionListener((ActionEvent e) -> {
                try {
                boolean isActiveZ1 = !inputZ1_Re.getText().isEmpty() || !inputZ1_Im.getText().isEmpty();
                boolean isActiveZ2 = !inputZ2_Re.getText().isEmpty() || !inputZ2_Im.getText().isEmpty();

                if (isActiveZ1 && !isActiveZ2) {
                    inpZ1_Re = Integer.parseInt(inputZ1_Re.getText());
                    inpZ1_Im = Integer.parseInt(inputZ1_Im.getText());
                    result.setText(Kalkulasi.kuadrat(inpZ1_Re, inpZ1_Im));
                } 
                else if (isActiveZ2 && !isActiveZ1) {
                    inpZ2_Re = Integer.parseInt(inputZ2_Re.getText());
                    inpZ2_Im = Integer.parseInt(inputZ2_Im.getText());
                    result.setText(Kalkulasi.kuadrat(inpZ2_Re, inpZ2_Im));
                } 
                else if(isActiveZ1 && isActiveZ2) {
                        result.setText("Isi hanya z1 atau z2");
                }
                else {
                    result.setText("Input Z1 atau Z2 harus diisi.");
                }
                }
                catch(Exception ex) {
                        result.setText(ex.getMessage());
                }
        });

        JButton kubik = new JButton(" x³ ");
        kubik.addActionListener((ActionEvent e) -> {
                try {
                boolean isActiveZ1 = !inputZ1_Re.getText().isEmpty() || !inputZ1_Im.getText().isEmpty();
                boolean isActiveZ2 = !inputZ2_Re.getText().isEmpty() || !inputZ2_Im.getText().isEmpty();

                if (isActiveZ1 && !isActiveZ2) {
                    inpZ1_Re = Integer.parseInt(inputZ1_Re.getText());
                    inpZ1_Im = Integer.parseInt(inputZ1_Im.getText());
                    result.setText(Kalkulasi.kubik(inpZ1_Re, inpZ1_Im));
                } 
                else if (isActiveZ2 && !isActiveZ1) {
                    inpZ2_Re = Integer.parseInt(inputZ2_Re.getText());
                    inpZ2_Im = Integer.parseInt(inputZ2_Im.getText());
                    result.setText(Kalkulasi.kubik(inpZ2_Re, inpZ2_Im));
                } 
                else if(isActiveZ1 && isActiveZ2) {
                        result.setText("Isi hanya z1 atau z2");
                }
                else {
                    result.setText("Input Z1 atau Z2 harus diisi.");
                }
                }
                catch(Exception ex) {
                        result.setText(ex.getMessage());
                }
        });

        JButton modulus = new JButton(" mod ");
        modulus.addActionListener((ActionEvent e) -> {
                try {
                boolean isActiveZ1 = !inputZ1_Re.getText().isEmpty() || !inputZ1_Im.getText().isEmpty();
                boolean isActiveZ2 = !inputZ2_Re.getText().isEmpty() || !inputZ2_Im.getText().isEmpty();

                if (isActiveZ1 && !isActiveZ2) {
                    inpZ1_Re = Integer.parseInt(inputZ1_Re.getText());
                    inpZ1_Im = Integer.parseInt(inputZ1_Im.getText());
                    result.setText(String.valueOf(Kalkulasi.modulus(inpZ1_Re, inpZ1_Im)));
                } 
                else if (isActiveZ2 && !isActiveZ1) {
                    inpZ2_Re = Integer.parseInt(inputZ2_Re.getText());
                    inpZ2_Im = Integer.parseInt(inputZ2_Im.getText());
                    result.setText(String.valueOf(Kalkulasi.modulus(inpZ2_Re, inpZ2_Im)));
                } 
                else if(isActiveZ1 && isActiveZ2) {
                        result.setText("Isi hanya z1 atau z2");
                }
                else {
                    result.setText("Input Z1 atau Z2 harus diisi.");
                }
                }
                catch(Exception ex) {
                        result.setText(ex.getMessage());
                }
        });

        JButton argumen = new JButton(" arg ");
        argumen.addActionListener((ActionEvent e) -> {
                try {
                boolean isActiveZ1 = !inputZ1_Re.getText().isEmpty() || !inputZ1_Im.getText().isEmpty();
                boolean isActiveZ2 = !inputZ2_Re.getText().isEmpty() || !inputZ2_Im.getText().isEmpty();

                if (isActiveZ1 && !isActiveZ2) {
                    inpZ1_Re = Integer.parseInt(inputZ1_Re.getText());
                    inpZ1_Im = Integer.parseInt(inputZ1_Im.getText());
                    result.setText(String.valueOf(Kalkulasi.argument(inpZ1_Re, inpZ1_Im)));
                } 
                else if (isActiveZ2 && !isActiveZ1) {
                    inpZ2_Re = Integer.parseInt(inputZ2_Re.getText());
                    inpZ2_Im = Integer.parseInt(inputZ2_Im.getText());
                    result.setText(String.valueOf(Kalkulasi.argument(inpZ2_Re, inpZ2_Im)));
                } 
                else if(isActiveZ1 && isActiveZ2) {
                        result.setText("Isi hanya z1 atau z2");
                }
                else {
                    result.setText("Input Z1 atau Z2 harus diisi.");
                }
                }
                catch(Exception ex) {
                        result.setText(ex.getMessage());
                }
        });

        JButton konjugate = new JButton(" z* ");
        konjugate.addActionListener((ActionEvent e) -> {
                try {
                boolean isActiveZ1 = !inputZ1_Re.getText().isEmpty() || !inputZ1_Im.getText().isEmpty();
                boolean isActiveZ2 = !inputZ2_Re.getText().isEmpty() || !inputZ2_Im.getText().isEmpty();

                if (isActiveZ1 && !isActiveZ2) {
                    inpZ1_Re = Integer.parseInt(inputZ1_Re.getText());
                    inpZ1_Im = Integer.parseInt(inputZ1_Im.getText());
                    result.setText(Kalkulasi.konjugat(inpZ1_Re, inpZ1_Im));
                } 
                else if (isActiveZ2 && !isActiveZ1) {
                    inpZ2_Re = Integer.parseInt(inputZ2_Re.getText());
                    inpZ2_Im = Integer.parseInt(inputZ2_Im.getText());
                    result.setText(Kalkulasi.konjugat(inpZ2_Re, inpZ2_Im));
                } 
                else if(isActiveZ1 && isActiveZ2) {
                        result.setText("Isi hanya z1 atau z2");
                }
                else {
                    result.setText("Input Z1 atau Z2 harus diisi.");
                }
                }
                catch(Exception ex) {
                        result.setText(ex.getMessage());
                }
        });

        JButton polar = new JButton(" polar ");
        polar.addActionListener((ActionEvent e) -> {
                try {
                boolean isActiveZ1 = !inputZ1_Re.getText().isEmpty() || !inputZ1_Im.getText().isEmpty();
                boolean isActiveZ2 = !inputZ2_Re.getText().isEmpty() || !inputZ2_Im.getText().isEmpty();

                if (isActiveZ1 && !isActiveZ2) {
                    inpZ1_Re = Integer.parseInt(inputZ1_Re.getText());
                    inpZ1_Im = Integer.parseInt(inputZ1_Im.getText());
                    result.setText(String.valueOf(Kalkulasi.polar(inpZ1_Re, inpZ1_Im)));
                } 
                else if (isActiveZ2 && !isActiveZ1) {
                    inpZ2_Re = Integer.parseInt(inputZ2_Re.getText());
                    inpZ2_Im = Integer.parseInt(inputZ2_Im.getText());
                    result.setText(String.valueOf(Kalkulasi.polar(inpZ2_Re, inpZ2_Im)));
                } 
                else if(isActiveZ1 && isActiveZ2) {
                        result.setText("Isi hanya z1 atau z2");
                }
                else {
                    result.setText("Input Z1 atau Z2 harus diisi.");
                }
                }
                catch(Exception ex) {
                        result.setText(ex.getMessage());
                }
        });

        JButton salin = new JButton(" salin ");
        salin.addActionListener((ActionEvent e) -> {
                try {
                    String hasilText = result.getText();
                    //Menciptakan clipboard untuk menampung text yang disalin
                    Clipboard salinClipboard = Toolkit.getDefaultToolkit().getSystemClipboard(); 
                    //Menampung text yang disalin
                    StringSelection stringSelection = new StringSelection(hasilText);
                    salinClipboard.setContents(stringSelection, null);
                }
                catch(Exception ex) {
                        result.setText(ex.getMessage());
                }
        });

        JButton clear = new JButton(" clear ");
        clear.addActionListener((ActionEvent e) -> {
            try {
                reset(inputZ1_Re);
                reset(inputZ2_Re);
                reset(inputZ1_Im);
                reset(inputZ2_Im);
                reset(result);
            }
            catch(Exception ex) {
                result.setText(ex.getMessage());
            }
        });
        
        tambah.setBackground(Color.WHITE);
        kurang.setBackground(Color.WHITE);
        kali.setBackground(Color.WHITE);
        bagi.setBackground(Color.WHITE);
        kuadrat.setBackground(Color.WHITE);
        kubik.setBackground(Color.WHITE);
        konjugate.setBackground(Color.WHITE);
        polar.setBackground(Color.WHITE);
        modulus.setBackground(Color.WHITE);
        argumen.setBackground(Color.WHITE);
        salin.setBackground(Color.WHITE);
        clear.setBackground(Color.WHITE);


        operatePanel.add(tambah);
        operatePanel.add(kurang);
        operatePanel.add(kali);
        operatePanel.add(bagi);
        operatePanel.add(kuadrat);
        operatePanel.add(kubik);
        operatePanel.add(modulus);
        operatePanel.add(argumen);
        operatePanel.add(konjugate);
        operatePanel.add(polar);
        operatePanel.add(salin);
        operatePanel.add(clear);


        downPanel.add(operatePanel);

        mainPanel.add(upPanel, BorderLayout.NORTH);
        mainPanel.add(downPanel, BorderLayout.SOUTH);
        add(mainPanel);
        setVisible(true);

    }
    
	public static void reset(JTextField textField) {
		textField.setText("");;
	}


    public static void main(String[] args) {
            SwingUtilities.invokeLater(GUI::new);
    }

}

