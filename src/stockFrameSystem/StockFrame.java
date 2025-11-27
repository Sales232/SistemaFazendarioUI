package stockFrameSystem;

import homeFrameSystem.HomeFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;

public class StockFrame extends JFrame {
    private DefaultTableModel tableModel;
    private JTable table;
    private List<Product> products = new ArrayList<>();

    public StockFrame() {
        setTitle("Sistema Fazenda - Controle de Estoque");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Painel superior
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Controle de Estoque");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        topPanel.add(titleLabel, BorderLayout.WEST);

        JButton backButton = new JButton("← Voltar");
        backButton.addActionListener(e -> {
            new HomeFrame().setVisible(true);
            dispose();
        });
        topPanel.add(backButton, BorderLayout.EAST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Tabela
        String[] columns = {"Código", "Produto", "Categoria", "Quantidade", "Unidade", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Painel de botões
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addButton = new JButton("Adicionar Produto");
        addButton.setBackground(new Color(33, 150, 243));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        JButton updateButton = new JButton("Atualizar Quantidade");
        updateButton.setFocusPainted(false);

        JButton removeButton = new JButton("Remover");
        removeButton.setBackground(new Color(244, 67, 54));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFocusPainted(false);

        addButton.addActionListener(e -> addProduct());
        updateButton.addActionListener(e -> updateQuantity());
        removeButton.addActionListener(e -> removeProduct());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(removeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

        // Adicionar produtos de exemplo
        addSampleProducts();
    }

    private void addSampleProducts() {
        products.add(new Product("001", "Ração Bovina", "Insumo", 500, "kg"));
        products.add(new Product("002", "Adubo NPK", "Insumo", 200, "kg"));
        products.add(new Product("003", "Sementes de Milho", "Insumo", 50, "kg"));
        updateTable();
    }

    private void addProduct() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField codeField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField categoryField = new JTextField();
        JTextField qtyField = new JTextField();
        JTextField unitField = new JTextField();

        panel.add(new JLabel("Código:"));
        panel.add(codeField);
        panel.add(new JLabel("Nome:"));
        panel.add(nameField);
        panel.add(new JLabel("Categoria:"));
        panel.add(categoryField);
        panel.add(new JLabel("Quantidade:"));
        panel.add(qtyField);
        panel.add(new JLabel("Unidade:"));
        panel.add(unitField);

        int result = JOptionPane.showConfirmDialog(this, panel,
                "Adicionar Produto", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String code = codeField.getText();
                String name = nameField.getText();
                String category = categoryField.getText();
                double qty = Double.parseDouble(qtyField.getText().replace(",", "."));
                String unit = unitField.getText();

                if (code.isEmpty() || name.isEmpty() || category.isEmpty() || unit.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Preencha todos os campos!", "Erro",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                products.add(new Product(code, name, category, qty, unit));
                updateTable();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Quantidade inválida!", "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void updateQuantity() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            Product p = products.get(selectedRow);

            String input = JOptionPane.showInputDialog(this,
                    "Nova quantidade de " + p.name + " (" + p.unit + "):",
                    p.quantity);

            if (input != null) {
                try {
                    double newQty = Double.parseDouble(input.replace(",", "."));
                    p.quantity = newQty;
                    updateTable();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                            "Quantidade inválida!", "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Selecione um produto!", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void removeProduct() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Deseja remover este produto?", "Confirmar",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                products.remove(selectedRow);
                updateTable();
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Selecione um produto!", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void updateTable() {
        tableModel.setRowCount(0);
        for (Product p : products) {
            String status = p.quantity > 10 ? "OK" : "BAIXO";
            tableModel.addRow(new Object[]{
                    p.code, p.name, p.category,
                    String.format("%.2f", p.quantity), p.unit, status
            });
        }
    }
}

// Classe de produto
class Product {
    String code;
    String name;
    String category;
    double quantity;
    String unit;

    Product(String code, String name, String category, double quantity, String unit) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.unit = unit;
    }
}