package homeFrameSystem;

import financeFrameSystem.FinanceFrame;
import stockFrameSystem.StockFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class HomeFrame extends JFrame {
    public HomeFrame() {
        setTitle("Sistema Fazenda - Home");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("Bem-vindo ao Sistema de Gerenciamento", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        panel.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(2, 2, 20, 20));
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
        buttonsPanel.setBackground(Color.WHITE);

        JButton financeButton = createMenuButton("Controle Financeiro",
                "Gerenciar receitas e despesas");
        JButton stockButton = createMenuButton("Controle de Estoque",
                "Gerenciar produtos e insumos");
        JButton reportsButton = createMenuButton("Relatórios",
                "Visualizar relatórios gerenciais");
        JButton exitButton = createMenuButton("Sair",
                "Sair do sistema");

        financeButton.addActionListener(e -> {
            new FinanceFrame().setVisible(true);
            dispose();
        });

        stockButton.addActionListener(e -> {
            new StockFrame().setVisible(true);
            dispose();
        });

        reportsButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Funcionalidade em desenvolvimento!",
                    "Relatórios", JOptionPane.INFORMATION_MESSAGE);
        });

        exitButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Deseja realmente sair?", "Confirmar",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        buttonsPanel.add(financeButton);
        buttonsPanel.add(stockButton);
        buttonsPanel.add(reportsButton);
        buttonsPanel.add(exitButton);

        panel.add(buttonsPanel, BorderLayout.CENTER);
        add(panel);
    }

    private JButton createMenuButton(String title, String subtitle) {
        JButton button = new JButton("<html><center>" + title +
                "<br><font size='3' color='gray'>" + subtitle +
                "</font></center></html>");
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setPreferredSize(new Dimension(250, 100));
        button.setFocusPainted(false);
        button.setBackground(new Color(245, 245, 245));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(230, 230, 230));
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(245, 245, 245));
            }
        });

        return button;
    }
}
