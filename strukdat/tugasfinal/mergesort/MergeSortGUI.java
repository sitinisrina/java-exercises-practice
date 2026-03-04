import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Arrays;
import java.util.Random;

public class MergeSortGUI extends JFrame {

    private int[] data;

    private JLabel dataLabel;
    private JLabel resultLabel;

    public MergeSortGUI() {
        setTitle("Merge Sort pada Array");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 260);
        setLocationRelativeTo(null);

        generateRandomArray();   // array random 10 bilangan
        initComponents();
    }

    // Membuat array berisi 10 bilangan acak (0–99).
    private void generateRandomArray() {
        Random rand = new Random();
        data = new int[10];

        for (int i = 0; i < data.length; i++) {
            data[i] = rand.nextInt(100);   // 0 s.d. 99
        }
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

        // ===== Panel tengah: tombol =====
        JPanel middlePanel = new JPanel(new GridBagLayout());
        middlePanel.setBorder(BorderFactory.createTitledBorder("Pengurutan dengan Merge Sort"));
        contentPanel.add(middlePanel, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.CENTER;

        JButton ascButton = new JButton("Sort Ascending");
        JButton descButton = new JButton("Sort Descending");
        JButton randomButton = new JButton("Randomize Array");

        gbc.gridx = 0;
        gbc.gridy = 0;
        middlePanel.add(ascButton, gbc);

        gbc.gridx = 1;
        middlePanel.add(descButton, gbc);

        gbc.gridx = 2;
        middlePanel.add(randomButton, gbc);

        // ===== Label hasil =====
        resultLabel = new JLabel("Hasil pengurutan akan tampil di sini.");
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        contentPanel.add(resultLabel, BorderLayout.SOUTH);

        // ===== Listener =====
        ascButton.addActionListener(this::onSortAscending);
        descButton.addActionListener(this::onSortDescending);

        randomButton.addActionListener(e -> {
            generateRandomArray();
            dataLabel.setText("Data array: " + Arrays.toString(data));
            resultLabel.setText("Hasil pengurutan akan tampil di sini.");
        });
    }

    private void onSortAscending(ActionEvent e) {
        int[] copy = Arrays.copyOf(data, data.length);  // supaya data asli kelihatan
        MergeSortLogic.mergeSortAscending(copy);

        resultLabel.setText("Hasil ascending: " + Arrays.toString(copy));
    }

    private void onSortDescending(ActionEvent e) {
        int[] copy = Arrays.copyOf(data, data.length);
        MergeSortLogic.mergeSortDescending(copy);

        resultLabel.setText("Hasil descending: " + Arrays.toString(copy));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MergeSortGUI().setVisible(true));
    }
}
