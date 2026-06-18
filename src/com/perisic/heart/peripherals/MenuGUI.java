package com.perisic.heart.peripherals;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map.Entry;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MenuGUI extends JFrame implements ActionListener {
    private static final long serialVersionUID = 1L;
    String player;
    LoginData ldata = new LoginData();

    public MenuGUI(String player) {
    this.player = player;
    setTitle("Game Menu");
    setSize(450, 500);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    JPanel panel = new JPanel(new GridBagLayout());
    panel.setBackground(Color.WHITE);
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(15, 15, 15, 15);
    gbc.gridx = 0;
    gbc.gridy = 0;

    JLabel titleLabel = new JLabel("Welcome, " + player + "!");
    titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
    panel.add(titleLabel, gbc);

    gbc.gridy++;
    JButton easy = createButton("Play Easy", new Color(144, 238, 144), "easy");
    panel.add(easy, gbc);

    gbc.gridy++;
    JButton medium = createButton("Play Medium", new Color(255, 255, 153), "medium");
    panel.add(medium, gbc);

    gbc.gridy++;
    JButton hard = createButton("Play Hard", new Color(255, 182, 193), "hard");
    panel.add(hard, gbc);

    // Rules button
    gbc.gridy++;
    JButton rules = createButton("Game Rules & Scoring", new Color(173, 216, 230), "rules");
    panel.add(rules, gbc);

    gbc.gridy++;
    JButton leader = createButton("View Leaderboard", new Color(200, 200, 255), "leader");
    panel.add(leader, gbc);

    add(panel);
    setVisible(true);
}

// Helper method
private JButton createButton(String text, Color bg, String cmd) {
    JButton btn = new JButton(text);
    btn.setActionCommand(cmd);
    btn.setFont(new Font("Arial", Font.PLAIN, 18));
    btn.setBackground(bg);
    btn.setForeground(Color.BLACK);
    btn.setFocusPainted(false);
    btn.addActionListener(this);
    return btn;
}
    @Override
public void actionPerformed(ActionEvent e) {
    String cmd = e.getActionCommand();
    if ("leader".equals(cmd)) {
        showLeaderboard();
    } else if ("rules".equals(cmd)) {
        new RulesGUI(player);  
    } else {
        new GameGUI(player, cmd).setVisible(true);
        dispose();
    }
}

    private void showLeaderboard() {
        JFrame leaderFrame = new JFrame("High Score Leaderboard");
        leaderFrame.setSize(300, 300);
        leaderFrame.setLocationRelativeTo(this);
        leaderFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        JLabel title = new JLabel("Leaderboard");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(new Color(76, 175, 80)); // Green
        panel.add(title, gbc);
        List<Entry<String, Integer>> board = ldata.getLeaderboard();
        for (int i = 0; i < board.size(); i++) {
            gbc.gridy++;
            Color color;
            if (i == 0)
                color = new Color(255, 215, 0); // Gold
            else if (i == 1)
                color = new Color(192, 192, 192); // Silver
            else if (i == 2)
                color = new Color(205, 127, 50); // Bronze
            else
                color = Color.BLACK;
            JLabel entry = new JLabel((i + 1) + ". " + board.get(i).getKey() + ": " + board.get(i).getValue());
            entry.setFont(new Font("Arial", Font.PLAIN, 14));
            entry.setForeground(color);
            panel.add(entry, gbc);
        }
        leaderFrame.add(panel);
        leaderFrame.setVisible(true);
    }
}