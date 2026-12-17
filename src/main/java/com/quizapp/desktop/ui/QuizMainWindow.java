package com.quizapp.desktop.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import com.quizapp.desktop.engine.QuizEngine;
import com.quizapp.desktop.model.Question;

/**
 * Standalone Desktop Window (JFrame) for the Java Quiz Game.
 */
public class QuizMainWindow extends JFrame {

    private final QuizEngine engine;
    private JLabel questionLabel;
    private JTextArea codeArea;
    private JButton[] optionButtons;
    private JLabel scoreLabel;
    private JLabel streakLabel;
    private JLabel timerLabel;
    private JProgressBar progressBar;

    public QuizMainWindow() {
        this.engine = new QuizEngine();
        initializeWindow();
        buildMenuBar();
        buildContent();
        loadNextQuestion();
    }

    private void initializeWindow() {
        setTitle("Java Software Architecture Quiz — Standalone Desktop Window");
        setSize(1000, 720);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null); // Center on screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    private void buildMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem newGameItem = new JMenuItem("New Quiz Game");
        newGameItem.addActionListener(e -> startNewGame());
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(newGameItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // Game Modes Menu
        JMenu modesMenu = new JMenu("Modes");
        JMenuItem classicItem = new JMenuItem("Classic Java Architecture Quiz");
        JMenuItem folderSorterItem = new JMenuItem("Structured Folder Sorter Challenge");
        modesMenu.add(classicItem);
        modesMenu.add(folderSorterItem);

        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About Java Quiz Standalone App");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Java Software Application Quiz v1.0\nBuilt with clean modular architecture.\nExplore structured packages!",
            "About", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(modesMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    private void buildContent() {
        // Top HUD Header
        JPanel topHud = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        topHud.setBackground(new Color(24, 30, 42));
        scoreLabel = new JLabel("Score: 0 pts");
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        streakLabel = new JLabel("Streak: 0x");
        streakLabel.setForeground(new Color(245, 158, 11));
        streakLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        timerLabel = new JLabel("Time: 30s");
        timerLabel.setForeground(new Color(56, 189, 248));

        topHud.add(scoreLabel);
        topHud.add(streakLabel);
        topHud.add(timerLabel);
        add(topHud, BorderLayout.NORTH);

        // Center Area (Question + Code + Choices)
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        questionLabel = new JLabel("Loading question...");
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        centerPanel.add(questionLabel, BorderLayout.NORTH);

        codeArea = new JTextArea();
        codeArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        codeArea.setEditable(false);
        codeArea.setBackground(new Color(15, 23, 42));
        codeArea.setForeground(new Color(226, 232, 240));
        JScrollPane scrollPane = new JScrollPane(codeArea);
        scrollPane.setPreferredSize(new Dimension(800, 240));
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // Options Grid (2x2)
        JPanel optionsPanel = new JPanel(new GridLayout(2, 2, 12, 12));
        optionButtons = new JButton[4];
        for (int i = 0; i < 4; i++) {
            final int idx = i;
            optionButtons[i] = new JButton("Option " + (i + 1));
            optionButtons[i].setFont(new Font("SansSerif", Font.PLAIN, 14));
            optionButtons[i].addActionListener(e -> handleAnswerSelected(idx));
            optionsPanel.add(optionButtons[i]);
        }
        centerPanel.add(optionsPanel, BorderLayout.SOUTH);
        add(centerPanel, BorderLayout.CENTER);

        // Bottom Status Bar
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        progressBar = new JProgressBar(0, 10);
        progressBar.setValue(1);
        statusBar.add(new JLabel("Java Standalone Engine · Running Locally"), BorderLayout.WEST);
        statusBar.add(progressBar, BorderLayout.EAST);
        add(statusBar, BorderLayout.SOUTH);
    }

    private void loadNextQuestion() {
        Question q = engine.getCurrentQuestion();
        if (q == null) {
            JOptionPane.showMessageDialog(this, "Quiz Finished! Final Score: " + engine.getScore());
            return;
        }
        questionLabel.setText("Q" + (engine.getCurrentIndex() + 1) + ": " + q.getTitle());
        codeArea.setText(q.getCodeSnippet() != null ? q.getCodeSnippet() : "// Concept: " + q.getQuestionText());
        String[] opts = q.getOptions();
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText((char)('A' + i) + ") " + opts[i]);
            optionButtons[i].setEnabled(true);
        }
    }

    private void handleAnswerSelected(int selectedIndex) {
        boolean correct = engine.submitAnswer(selectedIndex);
        if (correct) {
            JOptionPane.showMessageDialog(this, "Correct! +100 Points\n" + engine.getCurrentQuestion().getExplanation());
        } else {
            JOptionPane.showMessageDialog(this, "Incorrect.\n" + engine.getCurrentQuestion().getExplanation(), "Answer Result", JOptionPane.WARNING_MESSAGE);
        }
        scoreLabel.setText("Score: " + engine.getScore() + " pts");
        streakLabel.setText("Streak: " + engine.getStreak() + "x");
        engine.advance();
        loadNextQuestion();
    }

    private void startNewGame() {
        engine.reset();
        loadNextQuestion();
    }
}