package com.perisic.heart.peripherals;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import com.perisic.heart.engine.GameEngine;

public class GameGUI extends JFrame implements ActionListener {
    private GameEngine myGame;
    private BufferedImage currentGame;
    private String thePlayer;
    private LoginData ldata = new LoginData();

    private JLabel questArea;
    private JLabel infoLabel;
    private JLabel timerLabel;
    private JLabel feedbackLabel;
    private JLabel displayLabel;
    private Timer timer;
    private StringBuilder inputBuilder = new StringBuilder();
    private long gameStartTime;

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == timer) {
            long elapsed = (System.currentTimeMillis() - gameStartTime) / 1000;
            int remaining = myGame.getTimeLimit() - (int)elapsed;
            if (remaining < 0) remaining = 0;

            timerLabel.setText("Time: " + remaining + "s");
            timerLabel.setForeground(remaining <= 5 ? Color.RED : new Color(0, 100, 0));

            if (remaining <= 0) {
                timer.stop();
                feedbackLabel.setText("Time's up! No points.");
                feedbackLabel.setForeground(Color.RED);
                if (myGame.getLives() >= 0) myGame.decrementLives();
                nextQuestion();
            }
            return;
        }

        String cmd = e.getActionCommand();
        if (cmd.matches("\\d")) {
            inputBuilder.append(cmd);
            displayLabel.setText(inputBuilder.toString());
        } else if ("Clear".equals(cmd)) {
            inputBuilder.setLength(0);
            displayLabel.setText("0");
            feedbackLabel.setText("");
        } else if ("Submit".equals(cmd)) {
            submitAnswer();
        }
    }

    private void submitAnswer() {
        if (inputBuilder.length() == 0) return;

        int guess = Integer.parseInt(inputBuilder.toString());
        int timeUsed = (int) ((System.currentTimeMillis() - gameStartTime) / 1000);

        int points = myGame.checkSolution(guess, timeUsed);

        if (points > 0) {
            feedbackLabel.setText("Correct! +" + points + " pts (×" + String.format("%.1f", myGame.getStreakMultiplier()) + ")");
            feedbackLabel.setForeground(new Color(0, 140, 0));
        } else {
            feedbackLabel.setText("Wrong answer!");
            feedbackLabel.setForeground(Color.RED);
        }

        inputBuilder.setLength(0);
        displayLabel.setText("0");
        stopTimer();
        nextQuestion();
    }

    private void nextQuestion() {
        if (myGame.isGameOver()) {
            ldata.updateHighScore(thePlayer, myGame.getScore());
            JOptionPane.showMessageDialog(this,
                "<html><h2>Game Over!</h2><h3>Final Score: " + myGame.getScore() + "</h3></html>",
                "Game Over", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new MenuGUI(thePlayer).setVisible(true);
            return;
        }

        currentGame = myGame.nextGame();
        questArea.setIcon(new ImageIcon(currentGame));
        infoLabel.setText(getInfoHTML());
        feedbackLabel.setText("");
        resetTimer();
    }

    private String getInfoHTML() {
        String lives = myGame.hasInfiniteLives() ? "" : " | Lives: " + myGame.getLives();
        return "<html><center><b style='font-size:22px; color:#2c3e50;'>"
             + "Score: " + myGame.getScore()
             + " | Round: " + myGame.getGamesPlayed() + "/5"
             + " | Streak: " + myGame.getConsecutiveCorrects()
             + " <span style='color:#e74c3c'>(×" + String.format("%.1f", myGame.getStreakMultiplier()) + ")</span>"
             + lives + "</b></center></html>";
    }

    private void resetTimer() {
        gameStartTime = System.currentTimeMillis();
        timerLabel.setText("Time: " + myGame.getTimeLimit() + "s");
        timerLabel.setForeground(new Color(0, 100, 0));
        if (timer == null) timer = new Timer(200, this);
        timer.start();
    }

    private void stopTimer() {
        if (timer != null) timer.stop();
    }

    public GameGUI(String player, String difficulty) {
        thePlayer = player;
        setTitle("Heart Counting Game - " + difficulty.toUpperCase() + " Mode");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);  // Start maximized 

        myGame = new GameEngine(player, difficulty);
        currentGame = myGame.nextGame();

        // MAIN LAYOUT 
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout(30, 20));

        // LEFT: Question image 
        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBackground(Color.WHITE);
        questArea = new JLabel(new ImageIcon(currentGame));
        questArea.setHorizontalAlignment(JLabel.CENTER);
        leftPanel.add(questArea);
        add(leftPanel, BorderLayout.CENTER);

        // RIGHT: Calculator panel 
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(new Color(245, 250, 255));
        rightPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 150, 255), 4, true),
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));
        rightPanel.setPreferredSize(new Dimension(380, 600));
        rightPanel.setMaximumSize(new Dimension(380, Integer.MAX_VALUE));

        // Info label at top
        infoLabel = new JLabel(getInfoHTML(), SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(infoLabel);
        rightPanel.add(Box.createVerticalStrut(20));

        // Display
        displayLabel = new JLabel("0", SwingConstants.RIGHT);
        displayLabel.setFont(new Font("Consolas", Font.BOLD, 48));
        displayLabel.setOpaque(true);
        displayLabel.setBackground(Color.WHITE);
        displayLabel.setForeground(new Color(0, 100, 0));
        displayLabel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        displayLabel.setMaximumSize(new Dimension(320, 80));
        displayLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(displayLabel);
        rightPanel.add(Box.createVerticalStrut(25));

        // Number grid
        JPanel grid = new JPanel(new GridLayout(4, 3, 12, 12));
        grid.setMaximumSize(new Dimension(320, 400));
        String[] nums = {"7","8","9","4","5","6","1","2","3","","0",""};
        for (String n : nums) {
            if (n.isEmpty()) {
                grid.add(new JLabel(""));
            } else {
                JButton b = new JButton(n);
                b.setActionCommand(n);
                b.setFont(new Font("Arial", Font.BOLD, 32));
                b.setBackground(Color.WHITE);
                b.setFocusPainted(false);
                b.addActionListener(this);
                grid.add(b);
            }
        }
        rightPanel.add(grid);
        rightPanel.add(Box.createVerticalStrut(25));

        // Action buttons
        JPanel actions = new JPanel(new GridLayout(1, 2, 20, 0));
        actions.setMaximumSize(new Dimension(320, 80));

        JButton clear = new JButton("Clear");
        clear.setActionCommand("Clear");
        clear.setFont(new Font("Arial", Font.BOLD, 24));
        clear.setBackground(new Color(231, 76, 60));
        clear.setForeground(Color.WHITE);
        clear.setFocusPainted(false);
        clear.addActionListener(this);

        JButton submit = new JButton("Submit");
        submit.setActionCommand("Submit");
        submit.setFont(new Font("Arial", Font.BOLD, 24));
        submit.setBackground(new Color(46, 125, 50));
        submit.setForeground(Color.WHITE);
        submit.setFocusPainted(false);
        submit.addActionListener(this);

        actions.add(clear);
        actions.add(submit);
        rightPanel.add(actions);

        add(rightPanel, BorderLayout.EAST);

        // Timer + Feedback
        JPanel bottom = new JPanel(new GridLayout(2, 1, 10, 10));
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 50, 20, 50));

        timerLabel = new JLabel("Time: " + myGame.getTimeLimit() + "s", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 32));
        bottom.add(timerLabel);

        feedbackLabel = new JLabel(" ", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 24));
        bottom.add(feedbackLabel);

        add(bottom, BorderLayout.SOUTH);

        resetTimer();
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameGUI("Player", "hard"));
    }
}