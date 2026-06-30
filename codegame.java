import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import javax.swing.*;

public class codegame extends JFrame {

    private static final java.util.Map<String, String> JAVA_WORD_MEANINGS = new java.util.HashMap<>();
    private static final java.util.Map<String, String> PYTHON_WORD_MEANINGS = new java.util.HashMap<>();
    
    static {
        JAVA_WORD_MEANINGS.put("interface", "A blueprint of a class. It has static constants and abstract methods.");
        JAVA_WORD_MEANINGS.put("inheritance", "A mechanism in which one object acquires all the properties and behaviors of a parent object.");
        JAVA_WORD_MEANINGS.put("polymorphism", "The ability of an object to take on many forms.");
        JAVA_WORD_MEANINGS.put("encapsulation", "The mechanism of wrapping the data (variables) and code acting on the data (methods) together as a single unit.");
        JAVA_WORD_MEANINGS.put("bytecode", "The instruction set of the Java Virtual Machine (JVM).");
        JAVA_WORD_MEANINGS.put("compiler", "A program that translates source code written in a high-level language into machine code.");
        JAVA_WORD_MEANINGS.put("variable", "A container which holds the value while the Java program is executed.");
        JAVA_WORD_MEANINGS.put("object", "A real-world entity, and a runtime entity. It has state and behavior.");
        JAVA_WORD_MEANINGS.put("method", "A block of code or collection of statements or a set of instructions to perform a certain task.");
        JAVA_WORD_MEANINGS.put("class", "A blueprint or a template from which objects are created.");
        JAVA_WORD_MEANINGS.put("package", "A way to organize related classes and interfaces.");
        JAVA_WORD_MEANINGS.put("thread", "A lightweight sub-process, the smallest unit of processing.");
        JAVA_WORD_MEANINGS.put("exception", "An event that disrupts the normal flow of a program.");
        JAVA_WORD_MEANINGS.put("boolean", "A primitive data type that can hold true or false values.");
        JAVA_WORD_MEANINGS.put("integer", "A primitive data type used to store whole numbers.");
        JAVA_WORD_MEANINGS.put("string", "A sequence of characters.");
        JAVA_WORD_MEANINGS.put("abstract", "A keyword used for classes and methods that cannot be instantiated or must be implemented by subclasses.");
        JAVA_WORD_MEANINGS.put("static", "A keyword used for members that belong to the class itself, rather than to any specific object.");
        JAVA_WORD_MEANINGS.put("final", "A keyword used to make a variable, method, or class unchangeable.");

        PYTHON_WORD_MEANINGS.put("dictionary", "An unordered collection of data values, used to store data values like a map.");
        PYTHON_WORD_MEANINGS.put("tuple", "An immutable ordered sequence of items.");
        PYTHON_WORD_MEANINGS.put("lambda", "An anonymous function defined with the 'lambda' keyword.");
        PYTHON_WORD_MEANINGS.put("decorator", "A design pattern that allows behavior to be added to an object, dynamically, without affecting the behavior of other objects from the same class.");
        PYTHON_WORD_MEANINGS.put("iterator", "An object that can be iterated upon, meaning that you can traverse through all the values.");
        PYTHON_WORD_MEANINGS.put("generator", "A function that returns an iterator that produces a sequence of values when iterated over.");
        PYTHON_WORD_MEANINGS.put("list", "A mutable ordered sequence of items.");
        PYTHON_WORD_MEANINGS.put("module", "A file containing Python definitions and statements.");
        PYTHON_WORD_MEANINGS.put("string", "A sequence of characters.");
        PYTHON_WORD_MEANINGS.put("integer", "A whole number.");
        PYTHON_WORD_MEANINGS.put("float", "A number with a decimal point.");
        PYTHON_WORD_MEANINGS.put("boolean", "A data type that can hold True or False values.");
        PYTHON_WORD_MEANINGS.put("syntax", "The set of rules that defines how a Python program will be written.");
        PYTHON_WORD_MEANINGS.put("function", "A block of organized, reusable code that is used to perform a single, related action.");
        PYTHON_WORD_MEANINGS.put("variable", "A named storage location that holds a value.");
        PYTHON_WORD_MEANINGS.put("indentation", "The leading whitespace (spaces or tabs) before a statement, crucial for defining code blocks in Python.");
        PYTHON_WORD_MEANINGS.put("package", "A way of organizing related modules into a single directory hierarchy.");
        PYTHON_WORD_MEANINGS.put("library", "A collection of pre-written code that users can use to perform common tasks.");
        PYTHON_WORD_MEANINGS.put("script", "A program or sequence of instructions that is interpreted or carried out by another program rather than by the computer processor directly.");
    }

    // ASCII Art stages wrapped in HTML/pre for JLabel display
    private static final String[] STAGES = {
        // 0: Dead
        "<html><pre>" +
        "    +-----+\n" +
        "    |     |\n" +
        "    O     |\n" +
        "   /|\\    |\n" +
        "   / \\    |\n" +
        "          |\n" +
        "          |\n" +
        "  =========" +
        "</pre></html>",
        
        // 1: One leg
        "<html><pre>" +
        "    +-----+\n" +
        "    |     |\n" +
        "    O     |\n" +
        "   /|\\    |\n" +
        "   /      |\n" +
        "          |\n" +
        "          |\n" +
        "  =========" +
        "</pre></html>",
        
        // 2: No legs
        "<html><pre>" +
        "    +-----+\n" +
        "    |     |\n" +
        "    O     |\n" +
        "   /|\\    |\n" +
        "          |\n" +
        "          |\n" +
        "          |\n" +
        "  =========" +
        "</pre></html>",

        // 3: One arm
        "<html><pre>" +
        "    +-----+\n" +
        "    |     |\n" +
        "    O     |\n" +
        "   /|     |\n" +
        "          |\n" +
        "          |\n" +
        "          |\n" +
        "  =========" +
        "</pre></html>",

        // 4: Head and body
        "<html><pre>" +
        "    +-----+\n" +
        "    |     |\n" +
        "    O     |\n" +
        "    |     |\n" +
        "          |\n" +
        "          |\n" +
        "          |\n" +
        "  =========" +
        "</pre></html>",

        // 5: Head
        "<html><pre>" +
        "    +-----+\n" +
        "    |     |\n" +
        "    O     |\n" +
        "          |\n" +
        "          |\n" +
        "          |\n" +
        "          |\n" +
        "  =========" +
        "</pre></html>",

        // 6: Empty (Start)
        "<html><pre>" +
        "    +-----+\n" +
        "    |     |\n" +
        "          |\n" +
        "          |\n" +
        "          |\n" +
        "          |\n" +
        "          |\n" +
        "  =========" +
        "</pre></html>"
    };
    
    private static final int EASY_LIVES = 8;
    private static final int MEDIUM_LIVES = 6;
    private static final int HARD_LIVES = 4;

    private String word;
    private char[] wordDisplay;
    private List<String> guessedLetters;
    private int lives;
    private int maxLives;
    private String wordMeaning; // To store the meaning of the chosen word
    private boolean gameOver;

    // Project Flow Variables
    private String currentLanguage = "Java";
    private String currentDifficulty = "Medium";
    private final List<String> gameHistory = new ArrayList<>();
    private int highScore = 0;

    private JLabel hangmanLabel;
    private JLabel wordLabel;
    private JLabel guessedLabel;
    private JLabel livesLabel;
    private JTextField entry;
    private JButton submitButton;
    private JLabel encouragementLabel;
    private JLabel wordInfoLabel;

    // Card Layout to switch between Login and Game
    private JPanel cards;
    private CardLayout cardLayout;

    public codegame() {
        setTitle("Hangman Game");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window
        
        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);

        // Setup the screens
        JPanel landingPanel = createLandingPanel();
        JPanel menuPanel = createMenuPanel();
        JPanel setupPanel = createSetupPanel();
        JPanel gamePanel = createGamePanel();
        JPanel historyPanel = createHistoryPanel();

        cards.add(landingPanel, "LANDING");
        cards.add(menuPanel, "MENU");
        cards.add(setupPanel, "SETUP");
        cards.add(gamePanel, "GAME");
        cards.add(historyPanel, "HISTORY");

        add(cards);
        
        // Show landing screen initially
        cardLayout.show(cards, "LANDING");
    }

    private JPanel createLandingPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.decode("#F0F4F8"));
        panel.setBorder(BorderFactory.createEmptyBorder(100, 50, 100, 50));

        JLabel titleLabel = new JLabel("1. Hangman Game");
        titleLabel.setFont(new Font("Helvetica", Font.BOLD, 32));
        titleLabel.setForeground(Color.decode("#1E90FF"));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(titleLabel);

        panel.add(Box.createRigidArea(new Dimension(0, 50)));

        JButton startBtn = new JButton("Start");
        startBtn.setFont(new Font("Helvetica", Font.BOLD, 20));
        startBtn.setMaximumSize(new Dimension(200, 50));
        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        startBtn.addActionListener(e -> cardLayout.show(cards, "MENU"));
        panel.add(startBtn);

        return panel;
    }

    private JPanel createGamePanel() {
        JPanel mainFrame = new JPanel();
        mainFrame.setLayout(new BoxLayout(mainFrame, BoxLayout.Y_AXIS));
        mainFrame.setBackground(Color.decode("#F0F4F8"));
        mainFrame.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Hangman Game");
        titleLabel.setFont(new Font("Helvetica", Font.BOLD, 20));
        titleLabel.setForeground(Color.decode("#1E90FF"));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainFrame.add(titleLabel);
        mainFrame.add(Box.createRigidArea(new Dimension(0, 10)));

        // Hangman Display
        hangmanLabel = new JLabel();
        hangmanLabel.setFont(new Font("Courier New", Font.PLAIN, 14));
        hangmanLabel.setForeground(Color.decode("#333333"));
        hangmanLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainFrame.add(hangmanLabel);
        mainFrame.add(Box.createRigidArea(new Dimension(0, 10)));

        // Word Display
        wordLabel = new JLabel();
        wordLabel.setFont(new Font("Helvetica", Font.BOLD, 28));
        wordLabel.setForeground(Color.decode("#008000"));
        wordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainFrame.add(wordLabel);
        mainFrame.add(Box.createRigidArea(new Dimension(0, 10)));

        // Word Info / Highlighting
        wordInfoLabel = new JLabel(" ");
        wordInfoLabel.setFont(new Font("Helvetica", Font.ITALIC, 12));
        wordInfoLabel.setForeground(Color.GRAY);
        wordInfoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainFrame.add(wordInfoLabel);

        // Guessed Letters
        guessedLabel = new JLabel();
        guessedLabel.setFont(new Font("Helvetica", Font.PLAIN, 12));
        guessedLabel.setForeground(Color.decode("#555555"));
        guessedLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainFrame.add(guessedLabel);
        mainFrame.add(Box.createRigidArea(new Dimension(0, 5)));

        // Lives
        livesLabel = new JLabel();
        livesLabel.setFont(new Font("Helvetica", Font.BOLD, 14));
        livesLabel.setForeground(Color.decode("#DAA520"));
        livesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainFrame.add(livesLabel);
        mainFrame.add(Box.createRigidArea(new Dimension(0, 10)));

        // Encouragement Label
        encouragementLabel = new JLabel(" ");
        encouragementLabel.setFont(new Font("Helvetica", Font.BOLD, 12));
        encouragementLabel.setForeground(Color.decode("#FF69B4"));
        encouragementLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainFrame.add(encouragementLabel);
        mainFrame.add(Box.createRigidArea(new Dimension(0, 5)));

        // Input Frame
        JPanel inputFrame = new JPanel();
        inputFrame.setLayout(new FlowLayout());
        inputFrame.setBackground(Color.decode("#F0F4F8"));
        inputFrame.setAlignmentX(Component.CENTER_ALIGNMENT);

        entry = new JTextField(5);
        entry.setFont(new Font("Helvetica", Font.PLAIN, 14));
        entry.setHorizontalAlignment(JTextField.CENTER);
        inputFrame.add(entry);

        submitButton = new JButton("Guess");
        submitButton.setFont(new Font("Helvetica", Font.BOLD, 12));
        submitButton.addActionListener(e -> checkLetter());
        inputFrame.add(submitButton);

        mainFrame.add(inputFrame);

        // Back to Menu Button
        JButton restartButton = new JButton("Quit to Menu");
        restartButton.setFont(new Font("Helvetica", Font.BOLD, 12));
        restartButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        restartButton.addActionListener(e -> cardLayout.show(cards, "MENU"));
        mainFrame.add(Box.createRigidArea(new Dimension(0, 10)));
        mainFrame.add(restartButton);

        return mainFrame;
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.decode("#F0F4F8"));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel title = new JLabel("Main Menu");
        title.setFont(new Font("Helvetica", Font.BOLD, 30));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 40)));

        String[] buttons = {"New Game", "History", "High Score", "Reset", "Exit"};
        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setMaximumSize(new Dimension(200, 40));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.addActionListener(e -> {
                switch (text) {
                    case "New Game": cardLayout.show(cards, "SETUP"); break; 
                    case "High Score": JOptionPane.showMessageDialog(this, "Your High Score: " + highScore + " wins!"); break;
                    case "History": updateHistoryView(); cardLayout.show(cards, "HISTORY"); break;
                    case "Reset": resetGame(); break;
                    case "Exit": System.exit(0); break;
                }
            });
            panel.add(btn);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        return panel;
    }

    private JPanel createSetupPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.decode("#F0F4F8"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel title = new JLabel("Game Settings");
        title.setFont(new Font("Helvetica", Font.BOLD, 20));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; panel.add(new JLabel("Language:"), gbc);
        String[] langs = {"Java", "Python"};
        JComboBox<String> langBox = new JComboBox<>(langs);
        gbc.gridx = 1; panel.add(langBox, gbc);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("Difficulty:"), gbc);
        String[] diffs = {"Easy", "Medium", "Hard"};
        JComboBox<String> diffBox = new JComboBox<>(diffs);
        gbc.gridx = 1; panel.add(diffBox, gbc);

        JButton startBtn = new JButton("Start Game");
        startBtn.addActionListener(e -> {
            currentLanguage = (String) langBox.getSelectedItem();
            currentDifficulty = (String) diffBox.getSelectedItem();
            cardLayout.show(cards, "GAME");
            startGame();
        });
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(startBtn, gbc);
        SwingUtilities.invokeLater(() -> getRootPane().setDefaultButton(startBtn));

        return panel;
    }

    private JTextArea historyArea;
    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.decode("#F0F4F8"));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        panel.add(new JLabel("Match History", SwingConstants.CENTER), BorderLayout.NORTH);
        panel.add(new JScrollPane(historyArea), BorderLayout.CENTER);

        JButton backBtn = new JButton("Back to Menu");
        backBtn.addActionListener(e -> cardLayout.show(cards, "MENU"));
        panel.add(backBtn, BorderLayout.SOUTH);

        return panel;
    }

    private void updateHistoryView() {
        StringBuilder sb = new StringBuilder();
        if (gameHistory.isEmpty()) {
            sb.append("No games played yet.");
        } else {
            for (String record : gameHistory) {
                sb.append(record).append("\n");
            }
        }
        historyArea.setText(sb.toString());
    }

    private void resetGame() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to clear all history and progress?", "Reset", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            gameHistory.clear();
            currentLanguage = "Java"; // Reset to default
            currentDifficulty = "Medium"; // Reset to default
            JOptionPane.showMessageDialog(this, "All game data has been cleared.");
        }
    }

    private void startGame() {
        java.util.Map<String, String> currentWordMap = "Java".equals(currentLanguage) ? JAVA_WORD_MEANINGS : PYTHON_WORD_MEANINGS;
        
        // Filter by difficulty (simplified example)
        List<String> filtered = new ArrayList<>();
        for(String s : currentWordMap.keySet()) {
            if ("Easy".equals(currentDifficulty) && s.length() <= 6) filtered.add(s);
            else if ("Hard".equals(currentDifficulty) && s.length() > 8) filtered.add(s);
            else if ("Medium".equals(currentDifficulty)) filtered.add(s);
        }
        if (filtered.isEmpty()) filtered = new ArrayList<>(currentWordMap.keySet()); // Fallback to all words if filter yields nothing

        Random rand = new Random();
        word = filtered.get(rand.nextInt(filtered.size())).toUpperCase(); // Ensure word is uppercase for consistency
        wordMeaning = currentWordMap.get(word.toLowerCase()); // Get meaning using lowercase key
        
        wordDisplay = new char[word.length()];
        Arrays.fill(wordDisplay, '_');
        
        guessedLetters = new ArrayList<>(); // Reset guessed letters for new game
        
        switch(currentDifficulty) {
            case "Easy": lives = EASY_LIVES; break;
            case "Hard": lives = HARD_LIVES; break;
            default: lives = MEDIUM_LIVES;
        }
        maxLives = lives;
        gameOver = false;
        
        encouragementLabel.setText("You can do it!");
        wordInfoLabel.setText("Hint: A common " + currentLanguage + " keyword.");
        entry.setEnabled(true);
        submitButton.setEnabled(true);
        getRootPane().setDefaultButton(submitButton);
        
        updateDisplay();
    }

    private void updateDisplay() {
        // Word with spaces
        StringBuilder sb = new StringBuilder();
        for (char c : wordDisplay) {
            sb.append(c).append(" ");
        }
        wordLabel.setText(sb.toString().trim());
        
        livesLabel.setText("Lives: " + lives);
        
        Collections.sort(guessedLetters);
        guessedLabel.setText("Guessed: " + String.join(", ", guessedLetters));

        // Map lives to the 7 available ASCII stages (0-6)
        int stageIndex = Math.min(lives, 6);
        hangmanLabel.setText(STAGES[stageIndex]);
        
        // Encouragement logic
        if (lives <= 2 && lives > 0) {
            encouragementLabel.setText("Cheer up man, you can solve easily!");
            encouragementLabel.setForeground(Color.RED);
        } else if (lives == 0) {
            encouragementLabel.setText("Don't give up!");
        }

        wordLabel.setForeground(lives <= 2 ? Color.RED : Color.decode("#008000"));
    }

    private void checkLetter() {
        if (gameOver) return;

        String text = entry.getText().toUpperCase().trim();
        entry.setText("");

        if (text.length() != 1 || !Character.isLetter(text.charAt(0))) {
            JOptionPane.showMessageDialog(this, "Please enter a single letter (A-Z).", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String guessedLetter = String.valueOf(text.charAt(0));

        if (guessedLetters.contains(guessedLetter)) {
            JOptionPane.showMessageDialog(this, "You've already guessed '" + guessedLetter.toUpperCase() + "'.", "Already Guessed", JOptionPane.WARNING_MESSAGE);
            return;
        }

        guessedLetters.add(guessedLetter);

        if (word.contains(guessedLetter)) {
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guessedLetter.charAt(0)) {
                    wordDisplay[i] = guessedLetter.charAt(0);
                }
            }
        } else {
            lives--;
            // Flash effect
            hangmanLabel.setForeground(Color.RED);
            Timer timer = new Timer(200, e -> hangmanLabel.setForeground(Color.decode("#333333")));
            timer.setRepeats(false);
            timer.start();
            wordInfoLabel.setText(" "); // Clear this label as meaning is shown at end
        }

        updateDisplay();

        // Check Win
        boolean won = true;
        for (char c : wordDisplay) {
            if (c == '_') {
                won = false;
                break;
            }
        }
        if (won) {
            gameOver = true;
            entry.setEnabled(false);
            submitButton.setEnabled(false);
            highScore++; // Increment high score on win
            gameHistory.add("[WIN] " + currentLanguage + " - Word: " + word.toUpperCase() + " (Lives left: " + lives + ")");
            
            String winMessage = "Congrats! You won! The word was '" + word.toUpperCase() + "'.\nMeaning: " + wordMeaning;
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(this, winMessage, "Hangman", JOptionPane.INFORMATION_MESSAGE);
                cardLayout.show(cards, "MENU");
            });
            return;
        }

        // Check Loss
        if (lives == 0) {
            gameOver = true;
            entry.setEnabled(false);
            submitButton.setEnabled(false);
            gameHistory.add("[LOSS] " + currentLanguage + " - Word: " + word.toUpperCase() + " (No lives left)");
            
            String lossMessage = "Ok, try again. The word was '" + word.toUpperCase() + "'.\nMeaning: " + wordMeaning;
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(this, lossMessage, "Hangman", JOptionPane.INFORMATION_MESSAGE);
                cardLayout.show(cards, "MENU");
            });
        }
    }

    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Welcome to Website Hangman Game!", "Website Hangman Game", JOptionPane.INFORMATION_MESSAGE);
        SwingUtilities.invokeLater(() -> {
            new codegame().setVisible(true);
        });
    }
}