package com.Tubes;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class menu extends javax.swing.JFrame {
    private String dineOption;
    private String cash;
    private int Jumlahan = 0;
    private int TotalHarga = 0;
    private int TotalDiskon = 0;
    private int TotalHargaBersih = 0;
    public menu() {
        initComponents();
        loadpic1();
        loadpic2();
        loadpic3();
        loadpic4();
        loadpic5();
        loadpic6();
        loadpic7();
        loadpic8();
    }
    
    public menu(String dineOption, String cash){
        this.dineOption = dineOption;
        this.cash=cash;
        initComponents();
        loadpic1();
        loadpic2();
        loadpic3();
        loadpic4();
        loadpic5();
        loadpic6();
        loadpic7();
        loadpic8();
    }
    
    public void loadpic1(){
        ImageIcon gambar1 = new ImageIcon("\"C:\\Users\\Lenovo\\eclipse-workspace\\ProjectGUI\\src\\com\\Tubes\\nasgor jawa.jpg\"");
        pic1.setIcon(gambar1);
    }
    public void loadpic2() {
        ImageIcon gambar2 = new ImageIcon("\"C:\\Users\\Lenovo\\eclipse-workspace\\ProjectGUI\\src\\com\\Tubes\\bakmi kuah.jpg\"");
        pic2.setIcon(gambar2);
    }
    public void loadpic3(){
        ImageIcon gambar3 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\gudeg krecek.jpg");
        pic3.setIcon(gambar3);
    }    
    public void loadpic4(){
        ImageIcon gambar4 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\opor ayam.jpg");
        pic4.setIcon(gambar4);
    }
    public void loadpic5(){
        ImageIcon gambar5 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\mangut lele.jpg");
        pic5.setIcon(gambar5);
    }
    public void loadpic6(){
        ImageIcon gambar6 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\esteh.jpg");
        pic6.setIcon(gambar6);
    }
    public void loadpic7(){
        ImageIcon gambar7 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\air mineral.jpg");
        pic7.setIcon(gambar7);
    }
    public void loadpic8(){
        ImageIcon gambar8 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\kopi hitam.jpg");
        pic8.setIcon(gambar8);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        minuman = new javax.swing.JLabel();
        mangutlele = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        bakmikuah = new javax.swing.JLabel();
        gudegkrecek = new javax.swing.JLabel();
        oporayam = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        nasigorengjawa = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        harga21 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        makanan = new javax.swing.JLabel();
        pic1 = new javax.swing.JLabel();
        pic2 = new javax.swing.JLabel();
        pic3 = new javax.swing.JLabel();
        pic4 = new javax.swing.JLabel();
        btnmin4 = new javax.swing.JButton();
        count4 = new javax.swing.JTextField();
        btnplus4 = new javax.swing.JButton();
        pic5 = new javax.swing.JLabel();
        btnplus5 = new javax.swing.JButton();
        btnmin5 = new javax.swing.JButton();
        count5 = new javax.swing.JTextField();
        pic6 = new javax.swing.JLabel();
        pic7 = new javax.swing.JLabel();
        pic8 = new javax.swing.JLabel();
        btnplus6 = new javax.swing.JButton();
        btnmin6 = new javax.swing.JButton();
        count6 = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        btnplus7 = new javax.swing.JButton();
        btnmin7 = new javax.swing.JButton();
        count7 = new javax.swing.JTextField();
        btnplus8 = new javax.swing.JButton();
        btnmin8 = new javax.swing.JButton();
        count8 = new javax.swing.JTextField();
        btnmin1 = new javax.swing.JButton();
        count1 = new javax.swing.JTextField();
        btnplus1 = new javax.swing.JButton();
        btnmin2 = new javax.swing.JButton();
        count2 = new javax.swing.JTextField();
        btnplus2 = new javax.swing.JButton();
        btnmin3 = new javax.swing.JButton();
        count3 = new javax.swing.JTextField();
        btnplus3 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        txtTotalItem = new javax.swing.JTextField();
        tglDiskon5P = new javax.swing.JToggleButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        txtTotalHargaBersih = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        txtTotalHargaDiskon = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        tglDiskonOngkir = new javax.swing.JToggleButton();
        jLabel4 = new javax.swing.JLabel();
        btnNext = new javax.swing.JButton();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 255));

        minuman.setFont(new java.awt.Font("TT Interphases Pro Trl", 1, 18)); // NOI18N
        minuman.setText("MINUMAN");

        mangutlele.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        mangutlele.setText("Mangut Lele");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("25.000");

        bakmikuah.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        bakmikuah.setText("Bakmi Kuah");

        gudegkrecek.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        gudegkrecek.setText("Gudeg Krecek");

        oporayam.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        oporayam.setText("Opor Ayam");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("Teh");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("Air Mineral");

        nasigorengjawa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nasigorengjawa.setText("Nasi Goreng Jawa");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel12.setText("3.000");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel13.setText("18.000");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel14.setText("26.000");

        harga21.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        harga21.setText("21.000");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel16.setText("18.000");

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel17.setText("5.000");

        jLabel18.setFont(new java.awt.Font("Stay and Shine", 1, 36)); // NOI18N
        jLabel18.setText("MENU");

        makanan.setFont(new java.awt.Font("TT Interphases Pro Trl", 1, 18)); // NOI18N
        makanan.setText("MAKANAN");

        pic1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));

        pic2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));

        pic3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));

        pic4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));

        btnmin4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnmin4.setText("-");
        btnmin4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmin4ActionPerformed(evt);
            }
        });

        count4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        count4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        count4.setText("0");

        btnplus4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnplus4.setText("+");
        btnplus4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnplus4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnplus4ActionPerformed(evt);
            }
        });

        pic5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pic5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));

        btnplus5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnplus5.setText("+");
        btnplus5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnplus5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnplus5ActionPerformed(evt);
            }
        });

        btnmin5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnmin5.setText("-");
        btnmin5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmin5ActionPerformed(evt);
            }
        });

        count5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        count5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        count5.setText("0");

        pic6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));

        pic7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));

        pic8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));

        btnplus6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnplus6.setText("+");
        btnplus6.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnplus6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnplus6ActionPerformed(evt);
            }
        });

        btnmin6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnmin6.setText("-");
        btnmin6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmin6ActionPerformed(evt);
            }
        });

        count6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        count6.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        count6.setText("0");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel20.setText("Kopi Hitam");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel21.setText("5.000");

        btnplus7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnplus7.setText("+");
        btnplus7.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnplus7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnplus7ActionPerformed(evt);
            }
        });

        btnmin7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnmin7.setText("-");
        btnmin7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmin7ActionPerformed(evt);
            }
        });

        count7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        count7.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        count7.setText("0");

        btnplus8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnplus8.setText("+");
        btnplus8.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnplus8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnplus8ActionPerformed(evt);
            }
        });

        btnmin8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnmin8.setText("-");
        btnmin8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmin8ActionPerformed(evt);
            }
        });

        count8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        count8.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        count8.setText("0");

        btnmin1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnmin1.setText("-");
        btnmin1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmin1ActionPerformed(evt);
            }
        });

        count1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        count1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        count1.setText("0");
        count1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                count1ActionPerformed(evt);
            }
        });

        btnplus1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnplus1.setText("+");
        btnplus1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnplus1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnplus1ActionPerformed(evt);
            }
        });

        btnmin2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnmin2.setText("-");
        btnmin2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmin2ActionPerformed(evt);
            }
        });

        count2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        count2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        count2.setText("0");

        btnplus2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnplus2.setText("+");
        btnplus2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnplus2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnplus2ActionPerformed(evt);
            }
        });

        btnmin3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnmin3.setText("-");
        btnmin3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmin3ActionPerformed(evt);
            }
        });

        count3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        count3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        count3.setText("0");

        btnplus3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnplus3.setText("+");
        btnplus3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnplus3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnplus3ActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel19.setFont(new java.awt.Font("Stay and Shine", 0, 18)); // NOI18N
        jLabel19.setText("Pilih Diskon ! :");

        jLabel22.setFont(new java.awt.Font("Stay and Shine", 0, 18)); // NOI18N
        jLabel22.setText("Total Item :");

        txtTotalItem.setText("0");
        txtTotalItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalItemActionPerformed(evt);
            }
        });

        tglDiskon5P.setText("Apply");
        tglDiskon5P.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tglDiskon5PActionPerformed(evt);
            }
        });

        jLabel1.setText("Diskon 5%");

        jLabel23.setFont(new java.awt.Font("Stay and Shine", 0, 18)); // NOI18N
        jLabel23.setText("Harga Bersih :");

        jLabel24.setFont(new java.awt.Font("Stay and Shine", 0, 18)); // NOI18N
        jLabel24.setText("Harga Diskon :");

        txtTotalHargaDiskon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalHargaDiskonActionPerformed(evt);
            }
        });

        jLabel2.setText("Diskon 5000 ");

        tglDiskonOngkir.setText("Apply");
        tglDiskonOngkir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tglDiskonOngkirActionPerformed(evt);
            }
        });

        jLabel4.setText("minimal belanja 30000");

        btnNext.setText("Save and Next");
        btnNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel19)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btnNext)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel22)
                                .addComponent(jLabel23)
                                .addComponent(jLabel24))
                            .addGap(26, 26, 26)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtTotalHargaDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtTotalItem, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtTotalHargaBersih, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(16, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(tglDiskon5P))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(tglDiskonOngkir)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(tglDiskon5P))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2))
                    .addComponent(tglDiskonOngkir))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTotalItem, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel23)
                    .addComponent(txtTotalHargaBersih, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel24)
                    .addComponent(txtTotalHargaDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(btnNext)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(nasigorengjawa, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addComponent(makanan)
                                    .addGap(19, 19, 19)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnmin1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(count1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnplus1))
                            .addComponent(jLabel16)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(pic1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addGap(97, 97, 97))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pic3, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnmin2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(count2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnplus2))
                                    .addComponent(bakmikuah))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel14)
                            .addComponent(gudegkrecek)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pic2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnmin3)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(count3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnplus3))
                                    .addComponent(jLabel18))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pic4, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(harga21)
                                    .addComponent(oporayam)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnmin4)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(count4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnplus4)))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(mangutlele)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel3)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(btnmin5)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(count5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnplus5))
                                    .addComponent(pic5, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pic6, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(minuman)
                            .addComponent(jLabel7)
                            .addComponent(jLabel17)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnmin6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(count6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnplus6)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pic7, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8)
                            .addComponent(jLabel12)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnmin7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(count7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnplus7)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnmin8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(count8, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnplus8))
                            .addComponent(jLabel21)
                            .addComponent(pic8, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(8, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel18)
                .addGap(18, 18, 18)
                .addComponent(makanan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pic5, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pic1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pic3, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pic2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pic4, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(nasigorengjawa, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(bakmikuah))
                                .addGap(0, 2, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel13))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(gudegkrecek)
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel14)
                                .addGap(6, 6, 6))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(oporayam)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(harga21, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnplus2)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(count2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(btnmin2, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(btnplus1)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(count1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(btnmin1, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(btnplus3)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(count3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(btnmin3, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(btnplus4)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(count4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(btnmin4, javax.swing.GroupLayout.Alignment.LEADING)))
                        .addGap(12, 12, 12))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(count5, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(btnplus5))
                            .addComponent(btnmin5, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(mangutlele)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(minuman)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pic6, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pic7, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pic8, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(jLabel20))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel17)
                    .addComponent(jLabel12)
                    .addComponent(jLabel21))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnplus6)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(count6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addComponent(btnmin6, javax.swing.GroupLayout.Alignment.LEADING))
                    .addComponent(btnplus7)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(count7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addComponent(btnmin7, javax.swing.GroupLayout.Alignment.LEADING))
                    .addComponent(btnplus8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(count8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addComponent(btnmin8, javax.swing.GroupLayout.Alignment.LEADING)))
                .addGap(16, 16, 16))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>                        

    private void btnmin4ActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String a = count4.getText();
        int getcount4 = Integer.parseInt(a);
        getcount4 -= 1;
        count4.setText(String.valueOf(getcount4));
        Jumlahan = Jumlahan-1;
        
        //mengurangi total harga
        TotalHarga = TotalHarga-21000;
        
        //refresh box totalan secara otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                       

    private void btnplus4ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String a = count4.getText();
        int getcount4 = Integer.parseInt(a);
        getcount4 += 1;
        count4.setText(String.valueOf(getcount4));
        Jumlahan = Jumlahan+1;
        
        //nambahin total harga
        TotalHarga = TotalHarga+21000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                        

    private void btnplus5ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String a = count5.getText();
        int getcount5 = Integer.parseInt(a);
        getcount5 += 1;
        count5.setText(String.valueOf(getcount5));
        Jumlahan = Jumlahan+1;
        
        //nambahin total harga
        TotalHarga = TotalHarga+25000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                        

    private void btnmin5ActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String a = count5.getText();
        int getcount5 = Integer.parseInt(a);
        getcount5 -= 1;
        count5.setText(String.valueOf(getcount5));
        Jumlahan = Jumlahan-1;
        
        //ngurangin total harga
        TotalHarga = TotalHarga-25000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                       

    private void btnplus6ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String a = count6.getText();
        int getcount6 = Integer.parseInt(a);
        getcount6 += 1;
        count6.setText(String.valueOf(getcount6));
        Jumlahan = Jumlahan+1;
        
        //nambahin harga sesuai pesanan
        TotalHarga = TotalHarga+5000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                        

    private void btnmin6ActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String a = count6.getText();
        int getcount6 = Integer.parseInt(a);
        getcount6 -= 1;
        count6.setText(String.valueOf(getcount6));
        Jumlahan = Jumlahan-1;
        
        //ngurangin total harga
        TotalHarga = TotalHarga-5000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                       

    private void btnplus7ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String a = count7.getText();
        int getcount7 = Integer.parseInt(a);
        getcount7 += 1;
        count7.setText(String.valueOf(getcount7));
        Jumlahan = Jumlahan+1;
        
        //nambahin harga sesuai pesanan
        TotalHarga = TotalHarga+3000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                        

    private void btnmin7ActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String a = count7.getText();
        int getcount7 = Integer.parseInt(a);
        getcount7 -= 1;
        count7.setText(String.valueOf(getcount7));
        Jumlahan = Jumlahan-1;
        
        //ngurangin total harga
        TotalHarga = TotalHarga-3000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                       

    private void btnplus8ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String a = count8.getText();
        int getcount8 = Integer.parseInt(a);
        getcount8 += 1;
        count8.setText(String.valueOf(getcount8));
        Jumlahan = Jumlahan+1;
        
        //nambahin harga sesuai pesanan
        TotalHarga = TotalHarga+5000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                        

    private void btnmin8ActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String a = count8.getText();
        int getcount8 = Integer.parseInt(a);
        getcount8 -= 1;
        count8.setText(String.valueOf(getcount8));
        Jumlahan = Jumlahan-1;
        
        //ngurangin total harga
        TotalHarga = TotalHarga-5000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                       

    private void btnmin1ActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String a = count1.getText();
        int getcount1 = Integer.parseInt(a);
        getcount1 -= 1;
        count1.setText(String.valueOf(getcount1));
        Jumlahan = Jumlahan-1;
        //ngurangin total harga
        TotalHarga = TotalHarga-18000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                       

    private void btnplus1ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String a = count1.getText();
        int getcount1 = Integer.parseInt(a);
        getcount1 += 1;
        count1.setText(String.valueOf(getcount1));
        Jumlahan = Jumlahan+1;
        //nambahin harga sesuai pesanan
        TotalHarga = TotalHarga+18000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                        

    private void btnmin2ActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String a = count2.getText();
        int getcount2 = Integer.parseInt(a);
        getcount2 -= 1;
        count2.setText(String.valueOf(getcount2));
        Jumlahan = Jumlahan-1;
        
        //ngurangin total harga
        TotalHarga = TotalHarga-18000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                       

    private void btnplus2ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String a = count2.getText();
        int getcount2 = Integer.parseInt(a);
        getcount2 += 1;
        count2.setText(String.valueOf(getcount2));
        Jumlahan = Jumlahan+1;
        
        //nambahin total harga
        TotalHarga = TotalHarga+18000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                        

    private void btnmin3ActionPerformed(java.awt.event.ActionEvent evt) {                                        
        String a = count3.getText();
        int getcount3 = Integer.parseInt(a);
        getcount3 -= 1;
        count3.setText(String.valueOf(getcount3));
        Jumlahan = Jumlahan-1;
        
        //ngurangin total harga
        TotalHarga = TotalHarga-26000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                       

    private void btnplus3ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String a = count3.getText();
        int getcount3 = Integer.parseInt(a);
        getcount3 += 1;
        count3.setText(String.valueOf(getcount3));
        Jumlahan = Jumlahan+1;
        
        //nambahin total harga
        TotalHarga = TotalHarga+26000;
        
        //refresh box totalan scr otomatis
        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
        txtTotalItem.setText(String.valueOf(Jumlahan));
    }                                        

    private void count1ActionPerformed(java.awt.event.ActionEvent evt) {                                       

    }                                      

    private void txtTotalItemActionPerformed(java.awt.event.ActionEvent evt) {                                             
        
    }                                            

    private void tglDiskon5PActionPerformed(java.awt.event.ActionEvent evt) {                                            
        String x = txtTotalHargaBersih.getText();
        int gettotalbersih = Integer.parseInt(x);
        
        //formula diskon 5%
        int diskon = (gettotalbersih*5)/100;        
        if (tglDiskon5P.isSelected()) {
                   //apply diskon
                   TotalHarga = TotalHarga-diskon;
                   
                } else {
                    //unapply diskon
                    int diskoninvers = TotalHarga+diskon;
                    TotalHarga = diskoninvers;
                }
        txtTotalHargaDiskon.setText(String.valueOf(TotalHarga));
        System.out.println("diskon "+diskon);
        
    }                                           

    private void tglDiskonOngkirActionPerformed(java.awt.event.ActionEvent evt) {                                                
        String x = txtTotalHargaBersih.getText();
        int gettotalbersih = Integer.parseInt(x);
        
        if (tglDiskonOngkir.isSelected()){
            //cek minimal
            if(gettotalbersih<30000){
                JOptionPane.showMessageDialog(null, "Syarat dan Ketentuan tidak terpenuhi!", "Alert!", JOptionPane.ERROR_MESSAGE);
            } else {
                TotalHarga = TotalHarga - 5000;
            }
        } else {
            //unapply diskon
            if(gettotalbersih<30000){
                //gk ngapa"in
            } else {
                TotalHarga = TotalHarga +5000;
            }
        }
        txtTotalHargaDiskon.setText(String.valueOf(TotalHarga));
    }                                               

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {                                        
        //pass segala hal
        receipt a = new receipt(dineOption, cash, TotalHarga, TotalDiskon, TotalHargaBersih);
        a.setVisible(true);
    }                                       

    private void txtTotalHargaDiskonActionPerformed(java.awt.event.ActionEvent evt) {                                                    
        // TODO add your handling code here:
    }                                                   

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new menu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify                     
    private javax.swing.JLabel bakmikuah;
    private javax.swing.JButton btnNext;
    private javax.swing.JButton btnmin1;
    private javax.swing.JButton btnmin2;
    private javax.swing.JButton btnmin3;
    private javax.swing.JButton btnmin4;
    private javax.swing.JButton btnmin5;
    private javax.swing.JButton btnmin6;
    private javax.swing.JButton btnmin7;
    private javax.swing.JButton btnmin8;
    private javax.swing.JButton btnplus1;
    private javax.swing.JButton btnplus2;
    private javax.swing.JButton btnplus3;
    private javax.swing.JButton btnplus4;
    private javax.swing.JButton btnplus5;
    private javax.swing.JButton btnplus6;
    private javax.swing.JButton btnplus7;
    private javax.swing.JButton btnplus8;
    private javax.swing.JTextField count1;
    private javax.swing.JTextField count2;
    private javax.swing.JTextField count3;
    private javax.swing.JTextField count4;
    private javax.swing.JTextField count5;
    private javax.swing.JTextField count6;
    private javax.swing.JTextField count7;
    private javax.swing.JTextField count8;
    private javax.swing.JLabel gudegkrecek;
    private javax.swing.JLabel harga21;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel makanan;
    private javax.swing.JLabel mangutlele;
    private javax.swing.JLabel minuman;
    private javax.swing.JLabel nasigorengjawa;
    private javax.swing.JLabel oporayam;
    private javax.swing.JLabel pic1;
    private javax.swing.JLabel pic2;
    private javax.swing.JLabel pic3;
    private javax.swing.JLabel pic4;
    private javax.swing.JLabel pic5;
    private javax.swing.JLabel pic6;
    private javax.swing.JLabel pic7;
    private javax.swing.JLabel pic8;
    private javax.swing.JToggleButton tglDiskon5P;
    private javax.swing.JToggleButton tglDiskonOngkir;
    private javax.swing.JTextField txtTotalHargaBersih;
    private javax.swing.JTextField txtTotalHargaDiskon;
    private javax.swing.JTextField txtTotalItem;
    // End of variables declaration                   
}
//package com.Tubes;
//
//import java.awt.Image;
//import java.awt.event.ComponentAdapter;
//import java.awt.event.ComponentEvent;
//import javax.swing.ImageIcon;
//import javax.swing.JLabel;
//import javax.swing.JOptionPane;
//
//public class menu extends javax.swing.JFrame {
//    private String dineOption;
//    private String cash;
//    private int Jumlahan = 0;
//    private int TotalHarga = 0;
//    private int TotalDiskon = 0;
//    private int TotalHargaBersih = 0;
//    public menu() {
//        initComponents();
//        loadpic1();
//        loadpic2();
//        loadpic3();
//        loadpic4();
//        loadpic5();
//        loadpic6();
//        loadpic7();
//        loadpic8();        
//    }
//    
//    public menu(String dineOption, String cash){
//        this.dineOption = dineOption;
//        this.cash=cash;
//        initComponents();
//        loadpic1();
//        loadpic2();
//        loadpic3();
//        loadpic4();
//        loadpic5();
//        loadpic6();
//        loadpic7();
//        loadpic8();        
//    }
//    
//    public void loadpic1(){
//        ImageIcon gambar1 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\nasgorjaw.jpg");
//        pic1.setIcon(gambar1);
//    }
//    public void loadpic2() {
//        ImageIcon gambar2 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\bakmi kuah.jpg");
//        pic2.setIcon(gambar2);
//    }
//    public void loadpic3(){
//        ImageIcon gambar3 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\gudeg krecek.jpg");
//        pic3.setIcon(gambar3);
//    }    
//    public void loadpic4(){
//        ImageIcon gambar4 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\opor ayam.jpg");
//        pic4.setIcon(gambar4);
//    }
//    public void loadpic5(){
//        ImageIcon gambar5 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\mangut lele.jpg");
//        pic5.setIcon(gambar5);
//    }
//    public void loadpic6(){
//        ImageIcon gambar6 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\esteh.jpg");
//        pic6.setIcon(gambar6);
//    }
//    public void loadpic7(){
//        ImageIcon gambar7 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\air mineral.jpg");
//        pic7.setIcon(gambar7);
//    }
//    public void loadpic8(){
//        ImageIcon gambar8 = new ImageIcon("C:\\java\\tubesprakalpro\\src\\Gambar\\kopi hitam.jpg");
//        pic8.setIcon(gambar8);
//    }    
//
//    @SuppressWarnings("unchecked")
//    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
//    private void initComponents() {
//
//        jComboBox1 = new javax.swing.JComboBox<>();
//        minuman = new javax.swing.JLabel();
//        mangutlele = new javax.swing.JLabel();
//        jLabel3 = new javax.swing.JLabel();
//        bakmikuah = new javax.swing.JLabel();
//        gudegkrecek = new javax.swing.JLabel();
//        oporayam = new javax.swing.JLabel();
//        jLabel7 = new javax.swing.JLabel();
//        jLabel8 = new javax.swing.JLabel();
//        nasigorengjawa = new javax.swing.JLabel();
//        jLabel12 = new javax.swing.JLabel();
//        jLabel13 = new javax.swing.JLabel();
//        jLabel14 = new javax.swing.JLabel();
//        harga21 = new javax.swing.JLabel();
//        jLabel16 = new javax.swing.JLabel();
//        jLabel17 = new javax.swing.JLabel();
//        jLabel18 = new javax.swing.JLabel();
//        makanan = new javax.swing.JLabel();
//        pic1 = new javax.swing.JLabel();
//        pic2 = new javax.swing.JLabel();
//        pic3 = new javax.swing.JLabel();
//        pic4 = new javax.swing.JLabel();
//        btnmin4 = new javax.swing.JButton();
//        count4 = new javax.swing.JTextField();
//        btnplus4 = new javax.swing.JButton();
//        pic5 = new javax.swing.JLabel();
//        btnplus5 = new javax.swing.JButton();
//        btnmin5 = new javax.swing.JButton();
//        count5 = new javax.swing.JTextField();
//        pic6 = new javax.swing.JLabel();
//        pic7 = new javax.swing.JLabel();
//        pic8 = new javax.swing.JLabel();
//        btnplus6 = new javax.swing.JButton();
//        btnmin6 = new javax.swing.JButton();
//        count6 = new javax.swing.JTextField();
//        jLabel20 = new javax.swing.JLabel();
//        jLabel21 = new javax.swing.JLabel();
//        btnplus7 = new javax.swing.JButton();
//        btnmin7 = new javax.swing.JButton();
//        count7 = new javax.swing.JTextField();
//        btnplus8 = new javax.swing.JButton();
//        btnmin8 = new javax.swing.JButton();
//        count8 = new javax.swing.JTextField();
//        btnmin1 = new javax.swing.JButton();
//        count1 = new javax.swing.JTextField();
//        btnplus1 = new javax.swing.JButton();
//        btnmin2 = new javax.swing.JButton();
//        count2 = new javax.swing.JTextField();
//        btnplus2 = new javax.swing.JButton();
//        btnmin3 = new javax.swing.JButton();
//        count3 = new javax.swing.JTextField();
//        btnplus3 = new javax.swing.JButton();
//        jPanel1 = new javax.swing.JPanel();
//        jLabel19 = new javax.swing.JLabel();
//        jLabel22 = new javax.swing.JLabel();
//        txtTotalItem = new javax.swing.JTextField();
//        tglDiskon5P = new javax.swing.JToggleButton();
//        jLabel1 = new javax.swing.JLabel();
//        jLabel23 = new javax.swing.JLabel();
//        txtTotalHargaBersih = new javax.swing.JTextField();
//        jLabel24 = new javax.swing.JLabel();
//        txtTotalHargaDiskon = new javax.swing.JTextField();
//        jLabel2 = new javax.swing.JLabel();
//        tglDiskonOngkir = new javax.swing.JToggleButton();
//        jLabel4 = new javax.swing.JLabel();
//        btnNext = new javax.swing.JButton();
//
//        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
//
//        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
//        setBackground(new java.awt.Color(204, 204, 255));
//
//        minuman.setFont(new java.awt.Font("TT Interphases Pro Trl", 1, 18)); // NOI18N
//        minuman.setText("MINUMAN");
//
//        mangutlele.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        mangutlele.setText("Mangut Lele");
//
//        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        jLabel3.setText("25.000");
//
//        bakmikuah.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        bakmikuah.setText("Bakmi Kuah");
//
//        gudegkrecek.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        gudegkrecek.setText("Gudeg Krecek");
//
//        oporayam.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        oporayam.setText("Opor Ayam");
//
//        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        jLabel7.setText("Teh");
//
//        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        jLabel8.setText("Air Mineral");
//
//        nasigorengjawa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        nasigorengjawa.setText("Nasi Goreng Jawa");
//
//        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        jLabel12.setText("3.000");
//
//        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        jLabel13.setText("18.000");
//
//        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        jLabel14.setText("26.000");
//
//        harga21.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        harga21.setText("21.000");
//
//        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        jLabel16.setText("18.000");
//
//        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        jLabel17.setText("5.000");
//
//        jLabel18.setFont(new java.awt.Font("Stay and Shine", 1, 36)); // NOI18N
//        jLabel18.setText("MENU");
//
//        makanan.setFont(new java.awt.Font("TT Interphases Pro Trl", 1, 18)); // NOI18N
//        makanan.setText("MAKANAN");
//
//        pic1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));
//
//        pic2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));
//
//        pic3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));
//
//        pic4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));
//
//        btnmin4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnmin4.setText("-");
//        btnmin4.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnmin4ActionPerformed(evt);
//            }
//        });
//
//        count4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
//        count4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
//        count4.setText("0");
//
//        btnplus4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnplus4.setText("+");
//        btnplus4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
//        btnplus4.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnplus4ActionPerformed(evt);
//            }
//        });
//
//        pic5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
//        pic5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));
//
//        btnplus5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnplus5.setText("+");
//        btnplus5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
//        btnplus5.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnplus5ActionPerformed(evt);
//            }
//        });
//
//        btnmin5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnmin5.setText("-");
//        btnmin5.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnmin5ActionPerformed(evt);
//            }
//        });
//
//        count5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
//        count5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
//        count5.setText("0");
//
//        pic6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));
//
//        pic7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));
//
//        pic8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 255)));
//
//        btnplus6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnplus6.setText("+");
//        btnplus6.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
//        btnplus6.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnplus6ActionPerformed(evt);
//            }
//        });
//
//        btnmin6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnmin6.setText("-");
//        btnmin6.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnmin6ActionPerformed(evt);
//            }
//        });
//
//        count6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
//        count6.setHorizontalAlignment(javax.swing.JTextField.CENTER);
//        count6.setText("0");
//
//        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        jLabel20.setText("Kopi Hitam");
//
//        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
//        jLabel21.setText("5.000");
//
//        btnplus7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnplus7.setText("+");
//        btnplus7.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
//        btnplus7.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnplus7ActionPerformed(evt);
//            }
//        });
//
//        btnmin7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnmin7.setText("-");
//        btnmin7.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnmin7ActionPerformed(evt);
//            }
//        });
//
//        count7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
//        count7.setHorizontalAlignment(javax.swing.JTextField.CENTER);
//        count7.setText("0");
//
//        btnplus8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnplus8.setText("+");
//        btnplus8.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
//        btnplus8.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnplus8ActionPerformed(evt);
//            }
//        });
//
//        btnmin8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnmin8.setText("-");
//        btnmin8.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnmin8ActionPerformed(evt);
//            }
//        });
//
//        count8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
//        count8.setHorizontalAlignment(javax.swing.JTextField.CENTER);
//        count8.setText("0");
//
//        btnmin1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnmin1.setText("-");
//        btnmin1.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnmin1ActionPerformed(evt);
//            }
//        });
//
//        count1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
//        count1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
//        count1.setText("0");
//        count1.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                count1ActionPerformed(evt);
//            }
//        });
//
//        btnplus1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnplus1.setText("+");
//        btnplus1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
//        btnplus1.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnplus1ActionPerformed(evt);
//            }
//        });
//
//        btnmin2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnmin2.setText("-");
//        btnmin2.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnmin2ActionPerformed(evt);
//            }
//        });
//
//        count2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
//        count2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
//        count2.setText("0");
//
//        btnplus2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnplus2.setText("+");
//        btnplus2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
//        btnplus2.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnplus2ActionPerformed(evt);
//            }
//        });
//
//        btnmin3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnmin3.setText("-");
//        btnmin3.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnmin3ActionPerformed(evt);
//            }
//        });
//
//        count3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
//        count3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
//        count3.setText("0");
//
//        btnplus3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
//        btnplus3.setText("+");
//        btnplus3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
//        btnplus3.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnplus3ActionPerformed(evt);
//            }
//        });
//
//        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
//
//        jLabel19.setFont(new java.awt.Font("Stay and Shine", 0, 18)); // NOI18N
//        jLabel19.setText("Pilih Diskon ! :");
//
//        jLabel22.setFont(new java.awt.Font("Stay and Shine", 0, 18)); // NOI18N
//        jLabel22.setText("Total Item :");
//
//        txtTotalItem.setText("0");
//        txtTotalItem.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                txtTotalItemActionPerformed(evt);
//            }
//        });
//
//        tglDiskon5P.setText("Apply");
//        tglDiskon5P.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                tglDiskon5PActionPerformed(evt);
//            }
//        });
//
//        jLabel1.setText("Diskon 5%");
//
//        jLabel23.setFont(new java.awt.Font("Stay and Shine", 0, 18)); // NOI18N
//        jLabel23.setText("Harga Bersih :");
//
//        jLabel24.setFont(new java.awt.Font("Stay and Shine", 0, 18)); // NOI18N
//        jLabel24.setText("Harga Diskon :");
//
//        txtTotalHargaDiskon.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                txtTotalHargaDiskonActionPerformed(evt);
//            }
//        });
//
//        jLabel2.setText("Diskon 5000 ");
//
//        tglDiskonOngkir.setText("Apply");
//        tglDiskonOngkir.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                tglDiskonOngkirActionPerformed(evt);
//            }
//        });
//
//        jLabel4.setText("minimal belanja 30000");
//
//        btnNext.setText("Save and Next");
//        btnNext.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                btnNextActionPerformed(evt);
//            }
//        });
//
//        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
//        jPanel1.setLayout(jPanel1Layout);
//        jPanel1Layout.setHorizontalGroup(
//            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//            .addGroup(jPanel1Layout.createSequentialGroup()
//                .addContainerGap()
//                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                    .addComponent(jLabel19)
//                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
//                        .addComponent(btnNext)
//                        .addGroup(jPanel1Layout.createSequentialGroup()
//                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                .addComponent(jLabel22)
//                                .addComponent(jLabel23)
//                                .addComponent(jLabel24))
//                            .addGap(26, 26, 26)
//                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                .addComponent(txtTotalHargaDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                .addComponent(txtTotalItem, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                .addComponent(txtTotalHargaBersih, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)))))
//                .addContainerGap(16, Short.MAX_VALUE))
//            .addGroup(jPanel1Layout.createSequentialGroup()
//                .addGap(15, 15, 15)
//                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                    .addGroup(jPanel1Layout.createSequentialGroup()
//                        .addComponent(jLabel1)
//                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
//                        .addComponent(tglDiskon5P))
//                    .addGroup(jPanel1Layout.createSequentialGroup()
//                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addComponent(jLabel4)
//                            .addComponent(jLabel2))
//                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
//                        .addComponent(tglDiskonOngkir)))
//                .addContainerGap())
//        );
//        jPanel1Layout.setVerticalGroup(
//            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//            .addGroup(jPanel1Layout.createSequentialGroup()
//                .addContainerGap()
//                .addComponent(jLabel19)
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
//                    .addGroup(jPanel1Layout.createSequentialGroup()
//                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                            .addComponent(jLabel1)
//                            .addComponent(tglDiskon5P))
//                        .addGap(18, 18, 18)
//                        .addComponent(jLabel4)
//                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                        .addComponent(jLabel2))
//                    .addComponent(tglDiskonOngkir))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
//                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                    .addComponent(txtTotalItem, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
//                    .addComponent(jLabel22))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                    .addComponent(jLabel23)
//                    .addComponent(txtTotalHargaBersih, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                    .addComponent(jLabel24)
//                    .addComponent(txtTotalHargaDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                .addGap(8, 8, 8)
//                .addComponent(btnNext)
//                .addContainerGap())
//        );
//
//        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
//        getContentPane().setLayout(layout);
//        layout.setHorizontalGroup(
//            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//            .addGroup(layout.createSequentialGroup()
//                .addGap(23, 23, 23)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                    .addGroup(layout.createSequentialGroup()
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                .addComponent(nasigorengjawa, javax.swing.GroupLayout.Alignment.TRAILING)
//                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
//                                    .addComponent(makanan)
//                                    .addGap(19, 19, 19)))
//                            .addGroup(layout.createSequentialGroup()
//                                .addComponent(btnmin1)
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                .addComponent(count1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                .addComponent(btnplus1))
//                            .addComponent(jLabel16)
//                            .addGroup(layout.createSequentialGroup()
//                                .addGap(1, 1, 1)
//                                .addComponent(pic1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
//                        .addGap(18, 18, 18)
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
//                                .addComponent(jLabel13)
//                                .addGap(97, 97, 97))
//                            .addGroup(layout.createSequentialGroup()
//                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                    .addComponent(pic3, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                    .addGroup(layout.createSequentialGroup()
//                                        .addComponent(btnmin2)
//                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                        .addComponent(count2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                        .addComponent(btnplus2))
//                                    .addComponent(bakmikuah))
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addComponent(jLabel14)
//                            .addComponent(gudegkrecek)
//                            .addGroup(layout.createSequentialGroup()
//                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                    .addComponent(pic2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                    .addGroup(layout.createSequentialGroup()
//                                        .addComponent(btnmin3)
//                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                        .addComponent(count3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                        .addComponent(btnplus3))
//                                    .addComponent(jLabel18))
//                                .addGap(18, 18, 18)
//                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                    .addComponent(pic4, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                    .addComponent(harga21)
//                                    .addComponent(oporayam)
//                                    .addGroup(layout.createSequentialGroup()
//                                        .addComponent(btnmin4)
//                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                        .addComponent(count4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                        .addComponent(btnplus4)))
//                                .addGap(18, 18, 18)
//                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                    .addComponent(mangutlele)
//                                    .addGroup(layout.createSequentialGroup()
//                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                            .addComponent(jLabel3)
//                                            .addGroup(layout.createSequentialGroup()
//                                                .addComponent(btnmin5)
//                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                                .addComponent(count5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
//                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                        .addComponent(btnplus5))
//                                    .addComponent(pic5, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))))
//                    .addGroup(layout.createSequentialGroup()
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addComponent(pic6, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                            .addComponent(minuman)
//                            .addComponent(jLabel7)
//                            .addComponent(jLabel17)
//                            .addGroup(layout.createSequentialGroup()
//                                .addComponent(btnmin6)
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                .addComponent(count6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                .addComponent(btnplus6)))
//                        .addGap(18, 18, 18)
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addComponent(pic7, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                            .addComponent(jLabel8)
//                            .addComponent(jLabel12)
//                            .addGroup(layout.createSequentialGroup()
//                                .addComponent(btnmin7)
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                .addComponent(count7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                .addComponent(btnplus7)))
//                        .addGap(18, 18, 18)
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addGroup(layout.createSequentialGroup()
//                                .addComponent(btnmin8)
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                .addComponent(count8, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                .addComponent(btnplus8))
//                            .addComponent(jLabel21)
//                            .addComponent(pic8, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                            .addComponent(jLabel20))))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
//                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
//                .addContainerGap(8, Short.MAX_VALUE))
//        );
//        layout.setVerticalGroup(
//            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//            .addGroup(layout.createSequentialGroup()
//                .addGap(14, 14, 14)
//                .addComponent(jLabel18)
//                .addGap(18, 18, 18)
//                .addComponent(makanan)
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                    .addComponent(pic5, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                    .addComponent(pic1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                    .addComponent(pic3, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                    .addComponent(pic2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                    .addComponent(pic4, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                    .addGroup(layout.createSequentialGroup()
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addGroup(layout.createSequentialGroup()
//                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                                    .addComponent(nasigorengjawa, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                    .addComponent(bakmikuah))
//                                .addGap(0, 2, Short.MAX_VALUE)
//                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                    .addComponent(jLabel13))
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE))
//                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
//                                .addComponent(gudegkrecek)
//                                .addGap(0, 0, Short.MAX_VALUE)
//                                .addComponent(jLabel14)
//                                .addGap(6, 6, 6))
//                            .addGroup(layout.createSequentialGroup()
//                                .addComponent(oporayam)
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                .addComponent(harga21, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addComponent(btnplus2)
//                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
//                                .addComponent(count2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
//                                .addComponent(btnmin2, javax.swing.GroupLayout.Alignment.LEADING))
//                            .addComponent(btnplus1)
//                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
//                                .addComponent(count1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
//                                .addComponent(btnmin1, javax.swing.GroupLayout.Alignment.LEADING))
//                            .addComponent(btnplus3)
//                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
//                                .addComponent(count3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
//                                .addComponent(btnmin3, javax.swing.GroupLayout.Alignment.LEADING))
//                            .addComponent(btnplus4)
//                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
//                                .addComponent(count4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
//                                .addComponent(btnmin4, javax.swing.GroupLayout.Alignment.LEADING)))
//                        .addGap(12, 12, 12))
//                    .addGroup(layout.createSequentialGroup()
//                        .addGap(20, 20, 20)
//                        .addComponent(jLabel3)
//                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
//                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                                .addComponent(count5, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
//                                .addComponent(btnplus5))
//                            .addComponent(btnmin5, javax.swing.GroupLayout.Alignment.LEADING))
//                        .addGap(0, 0, Short.MAX_VALUE))
//                    .addGroup(layout.createSequentialGroup()
//                        .addComponent(mangutlele)
//                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
//                .addComponent(minuman)
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                    .addGroup(layout.createSequentialGroup()
//                        .addComponent(pic6, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                        .addGap(0, 0, Short.MAX_VALUE))
//                    .addGroup(layout.createSequentialGroup()
//                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                            .addComponent(pic7, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
//                            .addComponent(pic8, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
//                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                    .addComponent(jLabel7)
//                    .addComponent(jLabel8)
//                    .addComponent(jLabel20))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                    .addComponent(jLabel17)
//                    .addComponent(jLabel12)
//                    .addComponent(jLabel21))
//                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                    .addComponent(btnplus6)
//                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
//                        .addComponent(count6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
//                        .addComponent(btnmin6, javax.swing.GroupLayout.Alignment.LEADING))
//                    .addComponent(btnplus7)
//                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
//                        .addComponent(count7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
//                        .addComponent(btnmin7, javax.swing.GroupLayout.Alignment.LEADING))
//                    .addComponent(btnplus8)
//                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
//                        .addComponent(count8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
//                        .addComponent(btnmin8, javax.swing.GroupLayout.Alignment.LEADING)))
//                .addGap(16, 16, 16))
//            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
//                .addContainerGap()
//                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
//                .addContainerGap())
//        );
//
//        pack();
//        setLocationRelativeTo(null);
//    }// </editor-fold>//GEN-END:initComponents
//
//    private void btnmin4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmin4ActionPerformed
//        String a = count4.getText();
//        int getcount4 = Integer.parseInt(a);
//        getcount4 -= 1;
//        count4.setText(String.valueOf(getcount4));
//        Jumlahan = Jumlahan-1;
//        
//        //mengurangi total harga
//        TotalHarga = TotalHarga-21000;
//        
//        //refresh box totalan secara otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnmin4ActionPerformed
//
//    private void btnplus4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnplus4ActionPerformed
//        String a = count4.getText();
//        int getcount4 = Integer.parseInt(a);
//        getcount4 += 1;
//        count4.setText(String.valueOf(getcount4));
//        Jumlahan = Jumlahan+1;
//        
//        //nambahin total harga
//        TotalHarga = TotalHarga+21000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnplus4ActionPerformed
//
//    private void btnplus5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnplus5ActionPerformed
//        String a = count5.getText();
//        int getcount5 = Integer.parseInt(a);
//        getcount5 += 1;
//        count5.setText(String.valueOf(getcount5));
//        Jumlahan = Jumlahan+1;
//        
//        //nambahin total harga
//        TotalHarga = TotalHarga+25000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnplus5ActionPerformed
//
//    private void btnmin5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmin5ActionPerformed
//        String a = count5.getText();
//        int getcount5 = Integer.parseInt(a);
//        getcount5 -= 1;
//        count5.setText(String.valueOf(getcount5));
//        Jumlahan = Jumlahan-1;
//        
//        //ngurangin total harga
//        TotalHarga = TotalHarga-25000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnmin5ActionPerformed
//
//    private void btnplus6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnplus6ActionPerformed
//        String a = count6.getText();
//        int getcount6 = Integer.parseInt(a);
//        getcount6 += 1;
//        count6.setText(String.valueOf(getcount6));
//        Jumlahan = Jumlahan+1;
//        
//        //nambahin harga sesuai pesanan
//        TotalHarga = TotalHarga+5000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnplus6ActionPerformed
//
//    private void btnmin6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmin6ActionPerformed
//        String a = count6.getText();
//        int getcount6 = Integer.parseInt(a);
//        getcount6 -= 1;
//        count6.setText(String.valueOf(getcount6));
//        Jumlahan = Jumlahan-1;
//        
//        //ngurangin total harga
//        TotalHarga = TotalHarga-5000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnmin6ActionPerformed
//
//    private void btnplus7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnplus7ActionPerformed
//        String a = count7.getText();
//        int getcount7 = Integer.parseInt(a);
//        getcount7 += 1;
//        count7.setText(String.valueOf(getcount7));
//        Jumlahan = Jumlahan+1;
//        
//        //nambahin harga sesuai pesanan
//        TotalHarga = TotalHarga+3000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnplus7ActionPerformed
//
//    private void btnmin7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmin7ActionPerformed
//        String a = count7.getText();
//        int getcount7 = Integer.parseInt(a);
//        getcount7 -= 1;
//        count7.setText(String.valueOf(getcount7));
//        Jumlahan = Jumlahan-1;
//        
//        //ngurangin total harga
//        TotalHarga = TotalHarga-3000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnmin7ActionPerformed
//
//    private void btnplus8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnplus8ActionPerformed
//        String a = count8.getText();
//        int getcount8 = Integer.parseInt(a);
//        getcount8 += 1;
//        count8.setText(String.valueOf(getcount8));
//        Jumlahan = Jumlahan+1;
//        
//        //nambahin harga sesuai pesanan
//        TotalHarga = TotalHarga+5000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnplus8ActionPerformed
//
//    private void btnmin8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmin8ActionPerformed
//        String a = count8.getText();
//        int getcount8 = Integer.parseInt(a);
//        getcount8 -= 1;
//        count8.setText(String.valueOf(getcount8));
//        Jumlahan = Jumlahan-1;
//        
//        //ngurangin total harga
//        TotalHarga = TotalHarga-5000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnmin8ActionPerformed
//
//    private void btnmin1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmin1ActionPerformed
//        String a = count1.getText();
//        int getcount1 = Integer.parseInt(a);
//        getcount1 -= 1;
//        count1.setText(String.valueOf(getcount1));
//        Jumlahan = Jumlahan-1;
//        //ngurangin total harga
//        TotalHarga = TotalHarga-18000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnmin1ActionPerformed
//
//    private void btnplus1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnplus1ActionPerformed
//        String a = count1.getText();
//        int getcount1 = Integer.parseInt(a);
//        getcount1 += 1;
//        count1.setText(String.valueOf(getcount1));
//        Jumlahan = Jumlahan+1;
//        //nambahin harga sesuai pesanan
//        TotalHarga = TotalHarga+18000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnplus1ActionPerformed
//
//    private void btnmin2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmin2ActionPerformed
//        String a = count2.getText();
//        int getcount2 = Integer.parseInt(a);
//        getcount2 -= 1;
//        count2.setText(String.valueOf(getcount2));
//        Jumlahan = Jumlahan-1;
//        
//        //ngurangin total harga
//        TotalHarga = TotalHarga-18000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnmin2ActionPerformed
//
//    private void btnplus2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnplus2ActionPerformed
//        String a = count2.getText();
//        int getcount2 = Integer.parseInt(a);
//        getcount2 += 1;
//        count2.setText(String.valueOf(getcount2));
//        Jumlahan = Jumlahan+1;
//        
//        //nambahin total harga
//        TotalHarga = TotalHarga+18000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnplus2ActionPerformed
//
//    private void btnmin3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmin3ActionPerformed
//        String a = count3.getText();
//        int getcount3 = Integer.parseInt(a);
//        getcount3 -= 1;
//        count3.setText(String.valueOf(getcount3));
//        Jumlahan = Jumlahan-1;
//        
//        //ngurangin total harga
//        TotalHarga = TotalHarga-26000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnmin3ActionPerformed
//
//    private void btnplus3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnplus3ActionPerformed
//        String a = count3.getText();
//        int getcount3 = Integer.parseInt(a);
//        getcount3 += 1;
//        count3.setText(String.valueOf(getcount3));
//        Jumlahan = Jumlahan+1;
//        
//        //nambahin total harga
//        TotalHarga = TotalHarga+26000;
//        
//        //refresh box totalan scr otomatis
//        txtTotalHargaBersih.setText(String.valueOf(TotalHarga));
//        txtTotalItem.setText(String.valueOf(Jumlahan));
//    }//GEN-LAST:event_btnplus3ActionPerformed
//
//    private void count1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_count1ActionPerformed
//
//    }//GEN-LAST:event_count1ActionPerformed
//
//    private void txtTotalItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalItemActionPerformed
//        
//    }//GEN-LAST:event_txtTotalItemActionPerformed
//
//    private void tglDiskon5PActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tglDiskon5PActionPerformed
//        String x = txtTotalHargaBersih.getText();
//        int gettotalbersih = Integer.parseInt(x);
//        
//        //formula diskon 5%
//        int diskon = (gettotalbersih*5)/100;        
//        if (tglDiskon5P.isSelected()) {
//                   //apply diskon
//                   TotalHarga = TotalHarga-diskon;
//                   
//                } else {
//                    //unapply diskon
//                    int diskoninvers = TotalHarga+diskon;
//                    TotalHarga = diskoninvers;
//                }
//        txtTotalHargaDiskon.setText(String.valueOf(TotalHarga));
//        System.out.println("diskon "+diskon);
//        
//    }//GEN-LAST:event_tglDiskon5PActionPerformed
//
//    private void tglDiskonOngkirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tglDiskonOngkirActionPerformed
//        String x = txtTotalHargaBersih.getText();
//        int gettotalbersih = Integer.parseInt(x);
//        
//        if (tglDiskonOngkir.isSelected()){
//            //cek minimal
//            if(gettotalbersih<30000){
//                JOptionPane.showMessageDialog(null, "Syarat dan Ketentuan tidak terpenuhi!", "Alert!", JOptionPane.ERROR_MESSAGE);
//            } else {
//                TotalHarga = TotalHarga - 5000;
//            }
//        } else {
//            //unapply diskon
//            if(gettotalbersih<30000){
//                //gk ngapa"in
//            } else {
//                TotalHarga = TotalHarga +5000;
//            }
//        }
//        txtTotalHargaDiskon.setText(String.valueOf(TotalHarga));
//    }//GEN-LAST:event_tglDiskonOngkirActionPerformed
//
//    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextActionPerformed
//        //pass segala hal
//        receipt a = new receipt(dineOption, cash, TotalHarga, TotalDiskon, TotalHargaBersih);
//        a.setVisible(true);
//    }//GEN-LAST:event_btnNextActionPerformed
//
//    private void txtTotalHargaDiskonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalHargaDiskonActionPerformed
//        // TODO add your handling code here:
//    }//GEN-LAST:event_txtTotalHargaDiskonActionPerformed
//
//    /**
//     * @param args the command line arguments
//     */
//    public static void main(String args[]) {
//        /* Set the Nimbus look and feel */
//        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
//        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
//         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
//         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ClassNotFoundException ex) {
//            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (InstantiationException ex) {
//            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (IllegalAccessException ex) {
//            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
//            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//
//        /* Create and display the form */
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                new menu().setVisible(true);
//            }
//        });
//    }
//
//    // Variables declaration - do not modify//GEN-BEGIN:variables
//    private javax.swing.JLabel bakmikuah;
//    private javax.swing.JButton btnNext;
//    private javax.swing.JButton btnmin1;
//    private javax.swing.JButton btnmin2;
//    private javax.swing.JButton btnmin3;
//    private javax.swing.JButton btnmin4;
//    private javax.swing.JButton btnmin5;
//    private javax.swing.JButton btnmin6;
//    private javax.swing.JButton btnmin7;
//    private javax.swing.JButton btnmin8;
//    private javax.swing.JButton btnplus1;
//    private javax.swing.JButton btnplus2;
//    private javax.swing.JButton btnplus3;
//    private javax.swing.JButton btnplus4;
//    private javax.swing.JButton btnplus5;
//    private javax.swing.JButton btnplus6;
//    private javax.swing.JButton btnplus7;
//    private javax.swing.JButton btnplus8;
//    private javax.swing.JTextField count1;
//    private javax.swing.JTextField count2;
//    private javax.swing.JTextField count3;
//    private javax.swing.JTextField count4;
//    private javax.swing.JTextField count5;
//    private javax.swing.JTextField count6;
//    private javax.swing.JTextField count7;
//    private javax.swing.JTextField count8;
//    private javax.swing.JLabel gudegkrecek;
//    private javax.swing.JLabel harga21;
//    private javax.swing.JComboBox<String> jComboBox1;
//    private javax.swing.JLabel jLabel1;
//    private javax.swing.JLabel jLabel12;
//    private javax.swing.JLabel jLabel13;
//    private javax.swing.JLabel jLabel14;
//    private javax.swing.JLabel jLabel16;
//    private javax.swing.JLabel jLabel17;
//    private javax.swing.JLabel jLabel18;
//    private javax.swing.JLabel jLabel19;
//    private javax.swing.JLabel jLabel2;
//    private javax.swing.JLabel jLabel20;
//    private javax.swing.JLabel jLabel21;
//    private javax.swing.JLabel jLabel22;
//    private javax.swing.JLabel jLabel23;
//    private javax.swing.JLabel jLabel24;
//    private javax.swing.JLabel jLabel3;
//    private javax.swing.JLabel jLabel4;
//    private javax.swing.JLabel jLabel7;
//    private javax.swing.JLabel jLabel8;
//    private javax.swing.JPanel jPanel1;
//    private javax.swing.JLabel makanan;
//    private javax.swing.JLabel mangutlele;
//    private javax.swing.JLabel minuman;
//    private javax.swing.JLabel nasigorengjawa;
//    private javax.swing.JLabel oporayam;
//    private javax.swing.JLabel pic1;
//    private javax.swing.JLabel pic2;
//    private javax.swing.JLabel pic3;
//    private javax.swing.JLabel pic4;
//    private javax.swing.JLabel pic5;
//    private javax.swing.JLabel pic6;
//    private javax.swing.JLabel pic7;
//    private javax.swing.JLabel pic8;
//    private javax.swing.JToggleButton tglDiskon5P;
//    private javax.swing.JToggleButton tglDiskonOngkir;
//    private javax.swing.JTextField txtTotalHargaBersih;
//    private javax.swing.JTextField txtTotalHargaDiskon;
//    private javax.swing.JTextField txtTotalItem;
//    // End of variables declaration//GEN-END:variables
//}
