import javax.swing.*;
import java.awt.*;

public class InsertionSortGUI extends JFrame {

    private JTextArea outputArea;
    private JTextField sizeField;

    public InsertionSortGUI() {
        setTitle("Insertion Sort Demo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        // ===== Warna Tema =====
        Color bgMain     = new Color(0xF2F2F2);
        Color bgTop      = new Color(0xE6E6FA);
        Color colorCase  = new Color(0xDCD0FF);
        Color colorPerf  = new Color(0xB5EAD7);
        Color colorClear = new Color(0xFFB3B3);

        setLayout(new BorderLayout());
        getContentPane().setBackground(bgMain);

        // ===== PANEL ATAS =====
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(bgTop);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(topPanel, BorderLayout.NORTH);

        // ===== GRID BUTTON TEST CASE =====
        JPanel casePanel = new JPanel(new GridLayout(2, 4, 8, 8));
        casePanel.setOpaque(false);

        JButton btnRandom    = styledButton("Random",                colorCase);
        JButton btnSorted    = styledButton("Already Sorted",        colorCase);
        JButton btnReverse   = styledButton("Reverse Sorted",        colorCase);
        JButton btnDuplicate = styledButton("All Duplicates",        colorCase);
        JButton btnSingle    = styledButton("Single Element",        colorCase);
        JButton btnEmpty     = styledButton("Empty Array",           colorCase);
        JButton btnNegative  = styledButton("With Negative Numbers", colorCase);
        JButton btnClear     = styledButton("Clear Output",          colorClear);

        casePanel.add(btnRandom);
        casePanel.add(btnSorted);
        casePanel.add(btnReverse);
        casePanel.add(btnDuplicate);
        casePanel.add(btnSingle);
        casePanel.add(btnEmpty);
        casePanel.add(btnNegative);
        casePanel.add(btnClear);

        topPanel.add(casePanel, BorderLayout.NORTH);

        // ===== PANEL PERFORMANCE =====
        JPanel perfPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        perfPanel.setOpaque(false);

        JLabel lblSize = new JLabel("Performance Test size n:");
        sizeField = new JTextField("10000", 8);
        JButton btnPerf = styledButton("Run Performance Test", colorPerf);

        perfPanel.add(lblSize);
        perfPanel.add(sizeField);
        perfPanel.add(btnPerf);

        topPanel.add(perfPanel, BorderLayout.SOUTH);

        // ===== TEXT AREA OUTPUT =====
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        outputArea.setBackground(Color.WHITE);
        outputArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(scrollPane, BorderLayout.CENTER);

        // ===== EVENT HANDLER =====
        btnRandom.addActionListener(e -> {
            Boolean ascending = askSortOrder();
            if (ascending == null) return;
            appendOutput(
                    InsertionSortLogic.runTestCase(
                            "Random",
                            InsertionSortLogic.getRandomCase(),
                            ascending
                    )
            );
        });

        btnSorted.addActionListener(e -> {
            Boolean ascending = askSortOrder();
            if (ascending == null) return;
            appendOutput(
                    InsertionSortLogic.runTestCase(
                            "Already Sorted",
                            InsertionSortLogic.getAlreadySortedCase(),
                            ascending
                    )
            );
        });

        btnReverse.addActionListener(e -> {
            Boolean ascending = askSortOrder();
            if (ascending == null) return;
            appendOutput(
                    InsertionSortLogic.runTestCase(
                            "Reverse Sorted",
                            InsertionSortLogic.getReverseSortedCase(),
                            ascending
                    )
            );
        });

        btnDuplicate.addActionListener(e -> {
            Boolean ascending = askSortOrder();
            if (ascending == null) return;
            appendOutput(
                    InsertionSortLogic.runTestCase(
                            "All Duplicates",
                            InsertionSortLogic.getAllDuplicatesCase(),
                            ascending
                    )
            );
        });

        btnSingle.addActionListener(e -> {
            Boolean ascending = askSortOrder();
            if (ascending == null) return;
            appendOutput(
                    InsertionSortLogic.runTestCase(
                            "Single Element",
                            InsertionSortLogic.getSingleElementCase(),
                            ascending
                    )
            );
        });

        btnEmpty.addActionListener(e -> {
            Boolean ascending = askSortOrder();
            if (ascending == null) return;
            appendOutput(
                    InsertionSortLogic.runTestCase(
                            "Empty Array",
                            InsertionSortLogic.getEmptyCase(),
                            ascending
                    )
            );
        });

        btnNegative.addActionListener(e -> {
            Boolean ascending = askSortOrder();
            if (ascending == null) return;
            appendOutput(
                    InsertionSortLogic.runTestCase(
                            "With Negative Numbers",
                            InsertionSortLogic.getWithNegativeNumbersCase(),
                            ascending
                    )
            );
        });

        btnPerf.addActionListener(e -> runPerformanceFromGUI());

        btnClear.addActionListener(e -> outputArea.setText(""));
    }

    // ===== Helper untuk styling button =====
    private JButton styledButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return btn;
    }

    // ===== Tanya urutan sorting ke user =====
    private Boolean askSortOrder() {
        String[] options = {"Ascending", "Descending"};
        int choice = JOptionPane.showOptionDialog(
                this,
                "Pilih metode pengurutan:",
                "Metode Sorting",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == JOptionPane.CLOSED_OPTION || choice < 0) {
            return null;        // user batal / tutup dialog
        }
        return choice == 0;     // 0 = Ascending, 1 = Descending
    }

    private void appendOutput(String text) {
        outputArea.append(text);
        outputArea.setCaretPosition(outputArea.getDocument().getLength());
    }

    private void runPerformanceFromGUI() {
        String input = sizeField.getText().trim();
        int n;
        try {
            n = Integer.parseInt(input);
            if (n <= 0) {
                JOptionPane.showMessageDialog(this,
                        "n harus > 0",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Masukkan bilangan bulat untuk n",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Boolean ascending = askSortOrder();
        if (ascending == null) {
            return;
        }

        String result = InsertionSortLogic.runPerformanceTest(n, ascending);
        appendOutput(result);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            InsertionSortGUI frame = new InsertionSortGUI();
            frame.setVisible(true);
        });
    }
}
