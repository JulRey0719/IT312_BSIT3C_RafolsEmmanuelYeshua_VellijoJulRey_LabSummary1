import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class PBoxGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}

// ---------- MAIN MENU ----------
class MainMenu extends JFrame {
    public MainMenu() {
        setTitle("PERMUTATIONS PBOX");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1, 10, 10));

        JButton spBoxBtn = new JButton("SPBOX");
        spBoxBtn.setBackground(Color.CYAN);
        JButton cpBoxBtn = new JButton("CPBOX");
        cpBoxBtn.setBackground(Color.PINK);
        JButton epBoxBtn = new JButton("EPBOX");
        epBoxBtn.setBackground(Color.YELLOW);

        spBoxBtn.addActionListener(e -> new SPBoxFrame().setVisible(true));
        cpBoxBtn.addActionListener(e -> new CPBoxFrame().setVisible(true));
        epBoxBtn.addActionListener(e -> new EPBoxFrame().setVisible(true));

        add(spBoxBtn);
        add(cpBoxBtn);
        add(epBoxBtn);
    }
}

// ---------- BASE FRAME (Reusable Layout) ----------
abstract class PBoxFrame extends JFrame {
    protected JTextField inputField;
    protected JTextArea resultArea;
    protected JTextArea explanationArea;

    public PBoxFrame(String title) {
        setTitle(title);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Enter Data:"));
        inputField = new JTextField(15);
        topPanel.add(inputField);

        JButton runBtn = new JButton("Generate");
        runBtn.addActionListener(e -> process());
        topPanel.add(runBtn);

        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setBorder(BorderFactory.createTitledBorder("Result"));

        explanationArea = new JTextArea();
        explanationArea.setEditable(false);
        explanationArea.setBorder(BorderFactory.createTitledBorder("Explanation"));

        centerPanel.add(new JScrollPane(resultArea));
        centerPanel.add(new JScrollPane(explanationArea));

        add(centerPanel, BorderLayout.CENTER);
    }

    protected abstract void process();
}

// ---------- SPBOX ----------
class SPBoxFrame extends PBoxFrame {
    public SPBoxFrame() {
        super("SPBOX");
    }

    @Override
    protected void process() {
        String data = inputField.getText().trim();
        if (data.length() != 5) {
            JOptionPane.showMessageDialog(this, "Please enter exactly 5 characters (letters or numbers).");
            return;
        }

        List<Character> chars = new ArrayList<>();
        for (char c : data.toCharArray()) chars.add(c);
        Collections.shuffle(chars);

        int replaceIndex = new Random().nextInt(chars.size());
        chars.set(replaceIndex, 'E');

        StringBuilder result = new StringBuilder();
        for (char c : chars) result.append(c);

        resultArea.setText(result.toString());
        explanationArea.setText("One random character was replaced by 'E' after shuffling.");
    }
}

// ---------- CPBOX ----------
class CPBoxFrame extends PBoxFrame {
    public CPBoxFrame() {
        super("CPBOX");
    }

    @Override
    protected void process() {
        String data = inputField.getText().trim();
        if (data.length() != 5) {
            JOptionPane.showMessageDialog(this, "Please enter exactly 5 characters (letters or numbers).");
            return;
        }

        List<Character> chars = new ArrayList<>();
        for (char c : data.toCharArray()) chars.add(c);
        Collections.shuffle(chars);

        List<Character> picked = new ArrayList<>(chars.subList(0, 3));

        int replaceIndex = new Random().nextInt(3);
        picked.set(replaceIndex, 'J');

        StringBuilder result = new StringBuilder();
        for (char c : picked) result.append(c);

        resultArea.setText(result.toString());
        explanationArea.setText("Three random characters were selected, one replaced with 'J'.");
    }
}

// ---------- EPBOX ----------
class EPBoxFrame extends PBoxFrame {
    public EPBoxFrame() {
        super("EPBOX");
    }

    @Override
    protected void process() {
        String data = inputField.getText().trim();
        if (data.length() != 3) {
            JOptionPane.showMessageDialog(this, "Please enter exactly 3 characters (letters or numbers).");
            return;
        }

        List<Character> chars = new ArrayList<>();
        for (char c : data.toCharArray()) chars.add(c);
        Collections.shuffle(chars);

        List<Character> expanded = new ArrayList<>(chars);
        expanded.add('E');
        expanded.add('J');
        Collections.shuffle(expanded);

        StringBuilder result = new StringBuilder();
        for (char c : expanded) result.append(c);

        resultArea.setText(result.toString());
        explanationArea.setText("Expanded to 5 slots with 'E' and 'J' randomly inserted.");
    }
}
