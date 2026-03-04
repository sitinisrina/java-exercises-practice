import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Arrays;
import java.util.Random;

public class LinearSearchGUI extends JFrame {

    private int[] data;

    private JLabel dataLabel;
    private JTextField keyField;
    private JLabel resultLabel;
    private JRadioButton depanRadio;
    private JRadioButton belakangRadio;

    public LinearSearchGUI() {
        setTitle("Linear Search pada Array");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 260);
        setLocationRelativeTo(null);

        generateRandomArray();   // array random 10 bilangan
        initComponents();
    }

    /**
     * Membuat array berisi 10 bilangan acak (0–99).
     */
    private void generateRandomArray() {
        Random rand = new Random();
        data = new int[10];

        for (int i = 0; i < data.length; i++) {
            data[i] = rand.nextInt(100);   // 0 s.d. 99
        }
        // tidak perlu sort, linear search bebas
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(contentPanel, BorderLayout.CENTER);

        // ===== Label data array =====
        dataLabel = new JLabel("Data array: " + Arrays.toString(data));
        dataLabel.setFont(new Font("Monospaced", Font.PLAIN, 14));
        contentPanel.add(dataLabel, BorderLayout.NORTH);

        // ===== Panel tengah: input + pilihan arah =====
        JPanel middlePanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.add(middlePanel, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Pencarian"));
        middlePanel.add(inputPanel, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Label "Masukkan angka..."
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel keyLabel = new JLabel("Masukkan angka yang dicari (key): ");
        inputPanel.add(keyLabel, gbc);

        // TextField untuk key
        gbc.gridx = 1;
        keyField = new JTextField(20);
        inputPanel.add(keyField, gbc);

        // Panel radio button (arah pencarian)
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        depanRadio = new JRadioButton("Dari Depan", true);
        belakangRadio = new JRadioButton("Dari Belakang");

        ButtonGroup group = new ButtonGroup();
        group.add(depanRadio);
        group.add(belakangRadio);

        radioPanel.add(new JLabel("Arah pencarian: "));
        radioPanel.add(depanRadio);
        radioPanel.add( belakangRadio);

        gbc.gridx = 1;
        gbc.gridy = 1;
        inputPanel.add(radioPanel, gbc);

        // Panel tombol
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");
        JButton randomButton = new JButton("Randomize Array");

        buttonPanel.add(searchButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(randomButton);

        gbc.gridx = 1;
        gbc.gridy = 2;
        inputPanel.add(buttonPanel, gbc);

        // ===== Label hasil =====
        resultLabel = new JLabel("Hasil pencarian akan tampil di sini.");
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        contentPanel.add(resultLabel, BorderLayout.SOUTH);

        // ===== Listener =====
        searchButton.addActionListener(this::onSearch);
        keyField.addActionListener(this::onSearch);  // Enter di field → search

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

        int posisi;

        if (depanRadio.isSelected()) {
            posisi = LinearSearchLogic.searchingLinearfrominFront(data, key);
        } else {
            posisi = LinearSearchLogic.searchingLinearfromBehind(data, key);
        }

        if (posisi != 0) {
            resultLabel.setText("Nomor " + key + " ditemukan pada urutan ke-" + posisi);
        } else {
            resultLabel.setText("Nomor " + key + " tidak ditemukan dalam array.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LinearSearchGUI().setVisible(true));
    }
}
