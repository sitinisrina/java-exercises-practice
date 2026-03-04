package com.Tubes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class tempatmakan extends JFrame {
	private static final long serialVersionUID = 7777047335476606342L;
	private JTextField nameField;

    public tempatmakan() {
        initComponents();
    }

    private void initComponents() {
        jPanel1 = new JPanel();
        dinein = new JButton();
        takeaway = new JButton();
        jLabel1 = new JLabel();
        nameLabel = new JLabel();
        nameField = new JTextField();

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        jPanel1.setBackground(Color.WHITE);
        jPanel1.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 0, Color.BLACK));
        jPanel1.setPreferredSize(new Dimension(560, 350));

        dinein.setFont(new Font("Segoe UI", Font.BOLD, 14));
        dinein.setText("DINE IN");
        dinein.setBorder(BorderFactory.createEtchedBorder());
        dinein.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                dineinActionPerformed(evt);
            }
        });

        takeaway.setFont(new Font("Segoe UI", Font.BOLD, 14));
        takeaway.setText("TAKEAWAY");
        takeaway.setBorder(BorderFactory.createEtchedBorder());
        takeaway.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                takeawayActionPerformed(evt);
            }
        });

        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        nameLabel.setText("Nama Pemesan:");

        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(50, 50, 50)
                    .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(dinein, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
                        .addComponent(takeaway, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
                        .addComponent(nameLabel)
                        .addComponent(nameField, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 135, Short.MAX_VALUE)
                    .addComponent(jLabel1)
                    .addGap(50, 50, 50))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(nameLabel)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(nameField, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
                    .addGap(30, 30, 30)
                    .addComponent(dinein, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                    .addGap(60, 60, 60)
                    .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(takeaway, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel1))
                    .addGap(70, 70, 70))
        );

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void takeawayActionPerformed(ActionEvent evt) {
        new pembayaran("Takeaway").setVisible(true);
        this.dispose();
    }

    private void dineinActionPerformed(ActionEvent evt) {
        new pembayaran("Dine In").setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
    	java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new tempatmakan().setVisible(true);
            }
        });
    }

    private JButton dinein;
    private JLabel jLabel1;
    private JPanel jPanel1;
    private JButton takeaway;
    private JLabel nameLabel;
}