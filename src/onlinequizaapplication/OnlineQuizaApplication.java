
import javax.swing.*;
import java.awt.*;

public class OnlineQuizaApplication extends JFrame {

    // Theme
    Color background = new Color(25, 30, 50);
    Color panelColor = new Color(42, 49, 75);
    Color purple = new Color(130, 90, 220);
    Color white = Color.WHITE;

    // Student details
    String studentName;
    String studentSection;

    // Quiz variables
    int currentQuestion = 0;
    int score = 0;

    String[][] questions = {
        {"What is the size of int in Java?",
         "2 bytes", "4 bytes", "8 bytes"},

        {"Which keyword creates an object?",
         "class", "new", "static"},

        {"Which is not a Java loop?",
         "for", "while", "repeat"}
    };

    int[] answers = {1, 1, 2};

    // GUI components
    CardLayout cardLayout;
    JPanel mainPanel;

    JTextField nameField;
    JTextField sectionField;

    JLabel questionLabel;
    JLabel questionNumberLabel;

    JRadioButton optionA;
    JRadioButton optionB;
    JRadioButton optionC;

    ButtonGroup buttonGroup;

    JLabel resultHeading;
    JLabel studentDetailsLabel;
    JLabel resultLabel;

    public OnlineQuizaApplication() {

        setTitle("Online Quiz Application");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createLoginScreen(), "LOGIN");
        mainPanel.add(createQuizScreen(), "QUIZ");
        mainPanel.add(createResultScreen(), "RESULT");

        add(mainPanel);

        cardLayout.show(mainPanel, "LOGIN");
    }

    // ---------------- LOGIN SCREEN ----------------

    private JPanel createLoginScreen() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(background);

        JPanel box = new JPanel();
        box.setPreferredSize(new Dimension(400, 350));
        box.setBackground(panelColor);
        box.setLayout(new GridLayout(8, 1, 10, 10));
        box.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));

        JLabel heading = new JLabel("ONLINE QUIZ", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(white);

        JLabel subtitle = new JLabel(
                "Enter your details to begin", JLabel.CENTER);
        subtitle.setForeground(white);

        nameField = new JTextField();
        sectionField = new JTextField();

        JLabel nameLabel = new JLabel("Student Name");
        JLabel sectionLabel = new JLabel("Section");

        nameLabel.setForeground(white);
        sectionLabel.setForeground(white);

        JButton startButton = new JButton("START QUIZ");
        styleButton(startButton);

        startButton.addActionListener(e -> startQuiz());

        box.add(heading);
        box.add(subtitle);
        box.add(nameLabel);
        box.add(nameField);
        box.add(sectionLabel);
        box.add(sectionField);
        box.add(new JLabel(""));
        box.add(startButton);

        panel.add(box);

        return panel;
    }

    private void startQuiz() {

        studentName = nameField.getText().trim();
        studentSection = sectionField.getText().trim();

        if (studentName.isEmpty() || studentSection.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please enter your name and section!");

            return;
        }

        currentQuestion = 0;
        score = 0;

        loadQuestion();

        cardLayout.show(mainPanel, "QUIZ");
    }

    // ---------------- QUIZ SCREEN ----------------

    private JPanel createQuizScreen() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(background);

        JPanel box = new JPanel();
        box.setPreferredSize(new Dimension(480, 380));
        box.setBackground(panelColor);
        box.setLayout(new GridLayout(7, 1, 10, 10));
        box.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        questionNumberLabel = new JLabel("Question 1");
        questionNumberLabel.setForeground(white);

        questionLabel = new JLabel("Question appears here");
        questionLabel.setForeground(white);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));

        optionA = new JRadioButton();
        optionB = new JRadioButton();
        optionC = new JRadioButton();

        optionA.setBackground(panelColor);
        optionB.setBackground(panelColor);
        optionC.setBackground(panelColor);

        optionA.setForeground(white);
        optionB.setForeground(white);
        optionC.setForeground(white);

        buttonGroup = new ButtonGroup();

        buttonGroup.add(optionA);
        buttonGroup.add(optionB);
        buttonGroup.add(optionC);

        JButton nextButton = new JButton("NEXT");
        styleButton(nextButton);

        nextButton.addActionListener(e -> nextQuestion());

        box.add(questionNumberLabel);
        box.add(questionLabel);
        box.add(optionA);
        box.add(optionB);
        box.add(optionC);
        box.add(new JLabel(""));
        box.add(nextButton);

        panel.add(box);

        return panel;
    }

    private void loadQuestion() {

        questionNumberLabel.setText(
                "Question " + (currentQuestion + 1)
                + " / " + questions.length);

        questionLabel.setText(questions[currentQuestion][0]);

        optionA.setText(questions[currentQuestion][1]);
        optionB.setText(questions[currentQuestion][2]);
        optionC.setText(questions[currentQuestion][3]);

        buttonGroup.clearSelection();
    }

    private void nextQuestion() {

        int selected = -1;

        if (optionA.isSelected()) {
            selected = 0;
        } else if (optionB.isSelected()) {
            selected = 1;
        } else if (optionC.isSelected()) {
            selected = 2;
        }

        if (selected == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select an answer!");

            return;
        }

        if (selected == answers[currentQuestion]) {
            score++;
        }

        currentQuestion++;

        if (currentQuestion < questions.length) {

            loadQuestion();

        } else {

            showResult();
        }
    }

    // ---------------- RESULT SCREEN ----------------

    private JPanel createResultScreen() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(background);

        JPanel box = new JPanel();
        box.setPreferredSize(new Dimension(500, 300));
        box.setBackground(panelColor);
        box.setLayout(new GridLayout(3, 1, 10, 10));

        box.setBorder(BorderFactory.createEmptyBorder(
                25, 30, 25, 30));

        resultHeading = new JLabel(
                "QUIZ COMPLETED!", JLabel.CENTER);

        resultHeading.setFont(
                new Font("Arial", Font.BOLD, 28));

        resultHeading.setForeground(white);

        studentDetailsLabel = new JLabel("", JLabel.CENTER);

        studentDetailsLabel.setFont(
                new Font("Arial", Font.BOLD, 20));

        studentDetailsLabel.setForeground(purple);

        resultLabel = new JLabel("", JLabel.CENTER);

        resultLabel.setFont(
                new Font("Arial", Font.BOLD, 24));

        resultLabel.setForeground(white);

        box.add(resultHeading);
        box.add(studentDetailsLabel);
        box.add(resultLabel);

        panel.add(box);

        return panel;
    }

    private void showResult() {

        resultHeading.setText("QUIZ COMPLETED!");

        studentDetailsLabel.setText(
                "<html><center>"
                + "Student: " + studentName
                + "<br>Section: " + studentSection
                + "</center></html>");

        resultLabel.setText(
                "Your Score: " + score
                + "/" + questions.length);

        cardLayout.show(mainPanel, "RESULT");
    }

    // ---------------- BUTTON DESIGN ----------------

    private void styleButton(JButton button) {

        button.setBackground(purple);
        button.setForeground(white);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
    }

    // ---------------- MAIN METHOD ----------------

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new OnlineQuizaApplication().setVisible(true);
        });
    }
}
