package financeFrameSystem;

import homeFrameSystem.HomeFrame;
import stockFrameSystem.Transacao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

    public class ReportFrame extends JFrame {

        private JTable tabela;
        private DefaultTableModel modeloTabela;

        private JTextField dataInicioField;
        private JTextField dataFimField;

        private List<Transacao> transacoes;

        private List<Transacao> lista;

        public ReportFrame(List<Transacao> lista) {
            this.lista = lista != null ? lista : new ArrayList<>();

        setTitle("Sistema Fazenda - Relatórios");
            setSize(900, 650);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);

            JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
            mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            JPanel topPanel = new JPanel(new BorderLayout());

            JLabel titleLabel = new JLabel("Relatórios Financeiros");
            titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

            JButton backButton = new JButton("← Voltar");
            backButton.addActionListener(e -> {
                new HomeFrame().setVisible(true);
                dispose();
            });

            topPanel.add(titleLabel, BorderLayout.WEST);
            topPanel.add(backButton, BorderLayout.EAST);

            mainPanel.add(topPanel, BorderLayout.NORTH);

            String[] colunas = {"Data", "Tipo", "Descrição", "Valor"};

            modeloTabela = new DefaultTableModel(colunas, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            tabela = new JTable(modeloTabela);
            tabela.setRowHeight(25);

            JScrollPane scrollPane = new JScrollPane(tabela);
            mainPanel.add(scrollPane, BorderLayout.CENTER);

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

            JButton filtrarButton = new JButton("Filtrar");
            JButton exportarButton = new JButton("Exportar Relatório");

            exportarButton.addActionListener(e -> JOptionPane.showMessageDialog(
                    this, "Função de exportação ainda não implementada."));

            buttonPanel.add(filtrarButton);
            buttonPanel.add(exportarButton);

            mainPanel.add(buttonPanel, BorderLayout.SOUTH);

            add(mainPanel);

            // Carrega todos os dados inicialmente
            carregarTabela(this.transacoes);
        }


        private void carregarTabela(List<Transacao> lista) {
            modeloTabela.setRowCount(0);

            for (Transacao t : lista) {
                modeloTabela.addRow(new Object[]{
                        t.date,
                        t.type,
                        t.description,
                        String.format("R$ %.2f", t.value)
                });
            }
        }
    }

