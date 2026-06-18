package com.perisic.heart.peripherals;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RulesGUI extends JFrame implements ActionListener {

    public RulesGUI(String player) {

        setTitle("Game Rules & Scoring");
        setSize(800, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        main.setBackground(Color.WHITE);

        JLabel title = new JLabel("How to Play & Scoring Rules");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setForeground(new Color(30, 60, 120));
        main.add(title);
        main.add(Box.createVerticalStrut(25));

        JTextArea rules = new JTextArea();
        rules.setText(
            "OBJECTIVE\n" +
            "Count the number of hearts in each image as fast and accurately as possible!\n\n" +

            "DIFFICULTY LEVELS\n" +
            "• EASY   → Infinite lives, 10 seconds per question\n" +
            "• MEDIUM → 3 lives, 7 seconds per question\n" +
            "• HARD   → 1 life, 4 seconds per question\n\n" +

            "SCORING SYSTEM \n" +
            "• Exact answer       → 10 points\n" +
            "• Off by 1           → 7 points\n" +
            "• Off by 2           → 4 points\n" +
            "• Wrong (>2 off)     → 0 points + lose a life (if not Easy mode)\n\n" +

            "BONUSES\n" +
            "• Time Bonus         → +1 point for each second remaining (max +5)\n" +
            "• Streak Multiplier  → Every correct answer increases multiplier:\n" +
            "     1 correct → ×1.5  2 correct → ×2.0  3 correct → ×2.5  4+ → ×3.0 (max)\n" +
            "     Wrong answer resets streak to ×1.0\n" +
            "• Difficulty Bonus   → Easy ×1 | Medium ×2 | Hard ×3\n" +
            "• Completion Bonus   → +50 points if you finish all 5 rounds!\n\n" +

            "EXAMPLE (Hard mode, exact answer in 1 second, 4-streak)\n" +
            "(10 accuracy + 3 time) × 3.0 streak × 3 difficulty = 117 points per question!\n\n" +

            "Perfect Hard run with instant answers → Over 1,300+ points possible!\n\n" +
            "Good luck, " + player + "! Go break the leaderboard!"
        );

        rules.setFont(new Font("Arial", Font.PLAIN, 18));
        rules.setEditable(false);
        rules.setBackground(Color.WHITE);
        rules.setLineWrap(true);
        rules.setWrapStyleWord(true);
        rules.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 255), 2, true));

        JScrollPane scroll = new JScrollPane(rules);
        scroll.setPreferredSize(new Dimension(700, 500));
        scroll.setMaximumSize(new Dimension(700, 600));
        scroll.setAlignmentX(Component.CENTER_ALIGNMENT);
        main.add(scroll);

        main.add(Box.createVerticalStrut(25));

        JButton closeBtn = new JButton("Got it! Let's Play →");
        closeBtn.setFont(new Font("Arial", Font.BOLD, 22));
        closeBtn.setBackground(new Color(46, 125, 50));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeBtn.setMaximumSize(new Dimension(300, 60));
        closeBtn.addActionListener(this);
        main.add(closeBtn);

        add(main);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        dispose();  // close the rules window
    }

}