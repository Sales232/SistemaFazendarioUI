package loginFrameSystem;

import homeFrameSystem.HomeFrame;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    // declaração de variáveis: senha e usuário

    private final JTextField userField;
    private final JPasswordField passField;

    public LoginFrame() {
        setTitle("LOGIN - SISTEMA DE GERENCIAMENTO FAZENDÁRIO");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        setLocationRelativeTo(null);
        setLayout(null);

        // criação do painel pra receber os inputs
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(14, 12, 12));
        panel.setBounds(0, 0, 800, 500);

        // criação do título in tela
        JLabel titleLabel = new JLabel("Sistema de Gerenciamento");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(85, 30, 250, 25);
        panel.add(titleLabel);

        // cria um subtitulo
        JLabel subtitleLabel = new JLabel("Fazenda");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setBounds(165, 55, 100, 20);
        panel.add(subtitleLabel);
        JLabel userLabel = new JLabel("Usuário:");
        userLabel.setBounds(70, 100, 80, 25);
        panel.add(userLabel);

        userField = new JTextField();
        userField.setBounds(150, 100, 165, 25);
        panel.add(userField);

        JLabel passLabel = new JLabel("Senha:");
        passLabel.setBounds(70, 140, 80, 25);
        panel.add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150, 140, 165, 25);
        panel.add(passField);

        JButton loginButton = new JButton("Entrar");
        loginButton.setBounds(150, 190, 100, 30);
        loginButton.setBackground(new Color(76, 175, 80));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        panel.add(loginButton);

        loginButton.addActionListener(e -> login());
        passField.addActionListener(e -> login());

        add(panel);
        setVisible(true);
    }

    private void login() {
        String user = userField.getText();
        String pass = new String(passField.getPassword());

        if (user.equals("admin") && pass.equals("admin")) {
            dispose();
            new HomeFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Usuário ou senha incorretos!\n\nUse: admin/admin", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}