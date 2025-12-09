package financeFrameSystem;

import homeFrameSystem.HomeFrame;
import stockFrameSystem.Transacao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;

import java.util.ArrayList;


public class FinanceFrame extends JFrame {
    private DefaultTableModel modeloTabela;
    private JTable tabela;
    private JLabel balanceLabel;
    private List<Transacao> transacoes = new ArrayList<>();
    private double balance = 0.0;

    public FinanceFrame() {
        setTitle("Sistema Fazenda - Controle Financeiro");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Painel superior

        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Controle Financeiro");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        topPanel.add(titleLabel, BorderLayout.WEST);

        JButton reportButton = new JButton("Relatórios");
        reportButton.addActionListener(e -> {
            new ReportFrame(transacoes).setVisible(true);
        });
        topPanel.add(reportButton);


        JButton backButton = new JButton("← Voltar");
        backButton.addActionListener(e -> {
            new HomeFrame().setVisible(true);
            dispose();
        });
        topPanel.add(backButton, BorderLayout.EAST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Painel de saldo
        JPanel saldoPanel = new JPanel();
        saldoPanel.setBackground(new Color(76, 175, 80));
        saldoPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        balanceLabel = new JLabel("Saldo Atual: R$ 0,00");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        balanceLabel.setForeground(Color.WHITE);

        saldoPanel.add(balanceLabel);

        mainPanel.add(saldoPanel, BorderLayout.CENTER);


        // Tabela
        String[] columns = {"Data", "Tipo", "Descrição", "Valor"};
        modeloTabela = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(modeloTabela);
        tabela.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(tabela);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Painel de botões
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addReceiptButton = new JButton("+ Receita");
        addReceiptButton.setBackground(new Color(76, 175, 80));
        addReceiptButton.setForeground(Color.WHITE);
        addReceiptButton.setFocusPainted(false);

        JButton addExpenseButton = new JButton("- Despesa");
        addExpenseButton.setBackground(new Color(244, 67, 54));
        addExpenseButton.setForeground(Color.WHITE);
        addExpenseButton.setFocusPainted(false);

        JButton removeButton = new JButton("Remover");
        removeButton.setFocusPainted(false);

        /*
        addReceiptButton.addActionListener(e -> addTransaction("RECEITA"));
        addExpenseButton.addActionListener(e -> addTransaction("DESPESA"));
        removeButton.addActionListener(e -> removeTransaction());
        */

        buttonPanel.add(addReceiptButton);
        buttonPanel.add(addExpenseButton);
        buttonPanel.add(removeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);
    }
}

    /*
    private void addTransaction(String type) {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField descField = new JTextField();
        JTextField valueField = new JTextField();

        panel.add(new JLabel("Descrição:"));
        panel.add(descField);
        panel.add(new JLabel("Valor (R$):"));
        panel.add(valueField);

        int result = JOptionPane.showConfirmDialog(this, panel,
                "Adicionar " + type, JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String desc = descField.getText();
                double value = Double.parseDouble(valueField.getText().replace(",", "."));

                if (desc.isEmpty() || value <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "Preencha todos os campos corretamente!",
                            "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String date = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
                Transacao t = new Transacao(date, type, desc, value);
                transacoes.add(t);

                if (type.equals("RECEITA")) {
                    balance += value;
                } else {
                    balance -= value;
                }

                updateTable();
                updateBalance();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Valor inválido!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void removeTransaction() {
        int selectedRow = tabela.getSelectedRow();
        if (selectedRow >= 0) {
            Transacao t = transacoes.get(selectedRow);
            if (t.type.equals("RECEITA")) {
                balance -= t.value;
            } else {
                balance += t.value;
            }
            transacoes.remove(selectedRow);
            updateTable();
            updateBalance();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Selecione uma transação!", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void updateTable() {
        modeloTabela.setRowCount(0);
        for (Transacao t : transacoes) {
            modeloTabela.addRow(new Object[]{
                    t.date, t.type, t.description,
                    String.format("R$ %.2f", t.value)
            });
        }
    }

    private void updateBalance() {
        balanceLabel.setText(String.format("Saldo Atual: R$ %.2f", balance));
        if (balance >= 0) {
            balanceLabel.getParent().setBackground(new Color(76, 175, 80));
        } else {
            balanceLabel.getParent().setBackground(new Color(244, 67, 54));
        }
    }
}
*/