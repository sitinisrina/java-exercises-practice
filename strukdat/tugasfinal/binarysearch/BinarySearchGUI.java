import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Arrays;
import java.util.Random;

public class BinarySearchGUI extends JFrame {

    private int[] data;

    private JLabel dataLabel;
    private JTextField keyField;
    private JLabel resultLabel;

    public BinarySearchGUI() {
        setTitle("Binary Search pada Array Terurut");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 250);
        setLocationRelativeTo(null);

        generateRandomArray();   // bangkitkan array random 10 bilangan
        initComponents();        // susun komponen GUI
    }

    /**
     * Membuat array berisi 10 bilangan acak (0–99) dan mengurutkannya.
     */
    private void generateRandomArray() {
        Random rand = new Random();
        data = new int[10];

        for (int i = 0; i < data.length; i++) {
            data[i] = rand.nextInt(100);   // 0 s.d. 99
        }

        Arrays.sort(data); // wajib supaya binary search valid
    }

    /**
     * Menyusun seluruh layout GUI.
     */
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(contentPanel, BorderLayout.CENTER);

        // ===== Label data array =====
        dataLabel = new JLabel("Data array: " + Arrays.toString(data));
        dataLabel.setFont(new Font("Monospaced", Font.PLAIN, 14));
        contentPanel.add(dataLabel, BorderLayout.NORTH);

        // ===== Panel input & tombol =====
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Pencarian"));
        contentPanel.add(inputPanel, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Label "Masukkan angka..."
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel keyLabel = new JLabel("Masukkan angka yang dicari (key): ");
        inputPanel.add(keyLabel, gbc);

        // TextField untuk key (diperlebar)
        gbc.gridx = 1;
        keyField = new JTextField(20);
        inputPanel.add(keyField, gbc);

        // Panel tombol
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");
        JButton randomButton = new JButton("Randomize Array");

        buttonPanel.add(searchButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(randomButton);

        gbc.gridx = 1;
        gbc.gridy = 1;
        inputPanel.add(buttonPanel, gbc);

        // ===== Label hasil =====
        resultLabel = new JLabel("Hasil pencarian akan tampil di sini.");
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        contentPanel.add(resultLabel, BorderLayout.SOUTH);

        // ===== Event listener =====
        searchButton.addActionListener(this::onSearch);
        keyField.addActionListener(this::onSearch);  // tekan Enter = search

        clearButton.addActionListener(e -> {
            keyField.setText("");
            resultLabel.setText("Hasil pencarian akan tampil di sini.");
            keyField.requestFocus();
        });

        randomButton.addActionListener(e -> {
            generateRandomArray();
            dataLabel.setText("Data array: " + Arrays.toString(data));
            resultLabel.setText("Array baru telah dibangkitkan.");
            keyField.setText("");
            keyField.requestFocus();
        });
    }

    /**
     * Aksi ketika tombol Search / Enter ditekan.
     */
    private void onSearch(ActionEvent e) {
        String text = keyField.getText().trim();

        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Masukkan angka yang ingin dicari.",
                    "Input kosong",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int key;
        try {
            key = Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Key harus berupa bilangan bulat (integer).",
                    "Input tidak valid",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // Panggil logic yang dipisah di kelas lain
        int posisi = BinarySearchLogic.searchingBinary(data, key);

        if (posisi != 0) {
            resultLabel.setText("Angka " + key + " ditemukan pada urutan ke-" + posisi);
        } else {
            resultLabel.setText("Angka " + key + " tidak ditemukan dalam array.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BinarySearchGUI().setVisible(true);
        });
    }
}
