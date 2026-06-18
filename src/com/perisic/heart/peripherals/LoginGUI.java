package com.perisic.heart.peripherals;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginGUI extends JFrame {

    private static final long serialVersionUID = -6921462126880570161L;

    public static void main(String[] args) {
        new LoginGUI();
    }

    JButton blogin = new JButton("Login");
    JButton bsignup = new JButton("Sign Up");
    JPanel panel = new JPanel(new GridBagLayout());
    JTextField txuser = new JTextField(15);
    JPasswordField pass = new JPasswordField(15);
    JLabel userLabel = new JLabel("Username:");
    JLabel passLabel = new JLabel("Password:");
    JLabel titleLabel = new JLabel("Heart Game Login");
    LoginData ldata = new LoginData();

    public LoginGUI() {
        super("Login Authentication");
        setSize(400, 300);
        setLocationRelativeTo(null); // Center the frame
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titleLabel, gbc);
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(userLabel, gbc);
        gbc.gridx = 1;
        panel.add(txuser, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(passLabel, gbc);
        gbc.gridx = 1;
        panel.add(pass, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        blogin.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(blogin, gbc);
        gbc.gridx = 1;
        bsignup.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(bsignup, gbc);
        getContentPane().add(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        actionlogin();
        actionsignup();
    }

    public void actionlogin() {
        blogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String puname = txuser.getText();
                String ppaswd = String.valueOf(pass.getPassword()); 
                if (ldata.checkPassword(puname, ppaswd)) {
                    MenuGUI menu = new MenuGUI(puname);
                    menu.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Wrong Password / Username");
                    txuser.setText("");
                    pass.setText("");
                    txuser.requestFocus();
                }
            }
        });
    }

    public void actionsignup() {
        bsignup.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String puname = txuser.getText();
                String ppaswd = String.valueOf(pass.getPassword());
                if (puname.isEmpty() || ppaswd.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter username and password");
                    return;
                }
                if (ldata.users.containsKey(puname)) {
                    JOptionPane.showMessageDialog(null, "Username already exists. Please choose another.");
                    return;
                }
                ldata.signup(puname, ppaswd);
                JOptionPane.showMessageDialog(null, "Signed up successfully! You can now login.");
                txuser.setText("");
                pass.setText("");
            }
        });
    }
}