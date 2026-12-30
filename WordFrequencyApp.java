import java.awt.*;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** Swing user interface. */
public class WordFrequencyApp {
    private final WordCounter counter = new WordCounter();
    final JFrame frame = new JFrame("Word Frequency Counter");
    final JTextArea input = new JTextArea(6, 60);
    final JTextField search = new JTextField(15);
    final JComboBox<String> order = new JComboBox<>(new String[]{"Sort by Frequency", "Sort Alphabetically"});
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"Word", "Count"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    final JTextArea report = new JTextArea(4, 60);
    final JLabel result = new JLabel(" ");

    WordFrequencyApp() {
        input.setLineWrap(true);
        input.setWrapStyleWord(true);
        report.setEditable(false);
        report.setLineWrap(true);
        report.setWrapStyleWord(true);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controls.add(button("Analyze", this::analyze));
        controls.add(button("Clear", () -> { input.setText(""); search.setText(""); analyze(); }));
        controls.add(order);
        controls.add(new JLabel("  Word:"));
        controls.add(search);
        controls.add(button("Search", this::searchWord));
        controls.add(result);
        order.addActionListener(e -> showTable());

        JPanel top = new JPanel(new BorderLayout());
        top.add(new JLabel("Enter text:"), BorderLayout.NORTH);
        top.add(new JScrollPane(input));
        top.add(controls, BorderLayout.SOUTH);

        frame.add(top, BorderLayout.NORTH);
        frame.add(new JScrollPane(new JTable(model)));
        frame.add(new JScrollPane(report), BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 550);
        frame.setLocationRelativeTo(null);
    }

    private JButton button(String text, Runnable action) {
        JButton b = new JButton(text);
        b.addActionListener(e -> action.run());
        return b;
    }

    private void analyze() {
        counter.analyzeText(input.getText());
        result.setText(" ");
        showTable();
        report.setText("Total words: " + counter.totalWords()
                + "\nUnique words: " + counter.uniqueWords()
                + "\nMost frequent: " + counter.extreme(true)
                + "\nLeast frequent: " + counter.extreme(false));
    }

    private void showTable() {
        model.setRowCount(0);
        for (Map.Entry<String, Integer> e :
                order.getSelectedIndex() == 0 ? counter.byFrequency() : counter.alphabetical())
            model.addRow(new Object[]{e.getKey(), e.getValue()});
    }

    private void searchWord() {
        String word = search.getText().trim();
        result.setText(word.isEmpty() ? "Enter a word." : "Count: " + counter.count(word));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WordFrequencyApp().frame.setVisible(true));
    }
}
