import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Word {
    String english;
    String translation;
    String pronunciation;

    public Word(String english, String translation, String pronunciation) {
        this.english = english;
        this.translation = translation;
        this.pronunciation = pronunciation;
    }
}

public class LanguageLearningApp extends JFrame {

    private ArrayList<Word> vocabulary = new ArrayList<>();
    private int currentIndex = 0;
    private int score = 0;

    private JLabel wordLabel;
    private JLabel translationLabel;
    private JLabel pronunciationLabel;
    private JLabel scoreLabel;

    public LanguageLearningApp() {

        setTitle("Language Learning App");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        vocabulary.add(new Word("Hello", "Hola", "Ho-la"));
        vocabulary.add(new Word("Thank You", "Gracias", "Gra-see-as"));
        vocabulary.add(new Word("Good Morning", "Buenos Días", "Bwen-os Dee-as"));
        vocabulary.add(new Word("Friend", "Amigo", "A-mee-go"));
        vocabulary.add(new Word("Water", "Agua", "Ah-gwa"));

        JPanel topPanel = new JPanel();

        String[] categories = {"Vocabulary", "Grammar"};
        JComboBox<String> categoryBox = new JComboBox<>(categories);

        topPanel.add(new JLabel("Category: "));
        topPanel.add(categoryBox);

        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(4,1));

        wordLabel = new JLabel("", SwingConstants.CENTER);
        wordLabel.setFont(new Font("Arial", Font.BOLD, 24));

        translationLabel = new JLabel("", SwingConstants.CENTER);
        pronunciationLabel = new JLabel("", SwingConstants.CENTER);

        scoreLabel = new JLabel("Quiz Score: 0", SwingConstants.CENTER);

        centerPanel.add(wordLabel);
        centerPanel.add(translationLabel);
        centerPanel.add(pronunciationLabel);
        centerPanel.add(scoreLabel);

        add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton showBtn = new JButton("Show Translation");
        JButton nextBtn = new JButton("Next");
        JButton quizBtn = new JButton("Take Quiz");

        buttonPanel.add(showBtn);
        buttonPanel.add(nextBtn);
        buttonPanel.add(quizBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        displayWord();

        showBtn.addActionListener(e -> {
            translationLabel.setText(
                    "Translation: " +
                            vocabulary.get(currentIndex).translation);

            pronunciationLabel.setText(
                    "Pronunciation: " +
                            vocabulary.get(currentIndex).pronunciation);
        });

        nextBtn.addActionListener(e -> {

            currentIndex++;

            if (currentIndex >= vocabulary.size()) {
                currentIndex = 0;
            }

            displayWord();
        });

        quizBtn.addActionListener(e -> startQuiz());

        setVisible(true);
    }

    private void displayWord() {

        wordLabel.setText(
                "Word: " +
                        vocabulary.get(currentIndex).english);

        translationLabel.setText("");
        pronunciationLabel.setText("");
    }

    private void startQuiz() {

        score = 0;

        for (Word word : vocabulary) {

            String answer = JOptionPane.showInputDialog(
                    this,
                    "Translate: " + word.english);

            if (answer != null &&
                    answer.equalsIgnoreCase(word.translation)) {

                score++;
            }
        }

        scoreLabel.setText("Quiz Score: " +
                score + "/" + vocabulary.size());

        JOptionPane.showMessageDialog(
                this,
                "Quiz Completed!\nScore: "
                        + score + "/" + vocabulary.size());
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new LanguageLearningApp());
    }
}