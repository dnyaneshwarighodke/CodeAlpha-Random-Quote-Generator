import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class main {

    static String[][] quotes = {
            {"Believe in yourself and all that you are.", "Christian D. Larson"},
            {"Success is not final, failure is not fatal.", "Winston Churchill"},
            {"Dream big and dare to fail.", "Norman Vaughan"},
            {"The future depends on what you do today.", "Mahatma Gandhi"},
            {"Never give up because great things take time.", "Unknown"}
    };

    public static void main(String[] args) {

        JFrame frame = new JFrame("Random Quote Generator");
        frame.setSize(700, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Random Quote Generator", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JTextArea quoteArea = new JTextArea();
        quoteArea.setEditable(false);
        quoteArea.setLineWrap(true);
        quoteArea.setWrapStyleWord(true);
        quoteArea.setFont(new Font("Serif", Font.BOLD, 20));

        JLabel authorLabel = new JLabel("", SwingConstants.CENTER);
        authorLabel.setFont(new Font("Arial", Font.ITALIC, 18));

        JButton newQuoteBtn = new JButton("New Quote");
        newQuoteBtn.setFont(new Font("Arial", Font.BOLD, 18));

        Random random = new Random();

        Runnable showQuote = () -> {
            int index = random.nextInt(quotes.length);
            quoteArea.setText("\"" + quotes[index][0] + "\"");
            authorLabel.setText("- " + quotes[index][1]);
        };

        showQuote.run();

        newQuoteBtn.addActionListener(e -> showQuote.run());

        panel.add(title, BorderLayout.NORTH);
        panel.add(quoteArea, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(authorLabel, BorderLayout.NORTH);
        bottomPanel.add(newQuoteBtn, BorderLayout.SOUTH);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setVisible(true);
    }
}