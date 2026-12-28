import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Tela de vendas: exibe somente os produtos com status "Vendido".
 */
public class vendasVIEW extends javax.swing.JFrame {

    private JTable tabelaVendas;
    private DefaultTableModel modeloTabela;

    public vendasVIEW() {
        initComponents();
        listarProdutosVendidos();
    }

    private void initComponents() {
        setTitle("Vendas - LeiloesTDSat");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        JLabel titulo = new JLabel("Produtos Vendidos", JLabel.CENTER);
        titulo.setFont(new Font("Lucida Fax", Font.PLAIN, 18));

        modeloTabela = new DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Nome", "Valor", "Status"}) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaVendas = new JTable(modeloTabela);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(evt -> dispose());

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(titulo, BorderLayout.CENTER);

        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelRodape.add(btnVoltar);

        setLayout(new BorderLayout());
        add(painelTopo, BorderLayout.NORTH);
        add(new JScrollPane(tabelaVendas), BorderLayout.CENTER);
        add(painelRodape, BorderLayout.SOUTH);

        setSize(560, 420);
        setLocationRelativeTo(null);
    }

    private void listarProdutosVendidos() {
        try {
            modeloTabela.setRowCount(0);
            ArrayList<ProdutosDTO> vendidos = new ProdutosDAO().listarProdutosVendidos();

            for (ProdutosDTO produto : vendidos) {
                modeloTabela.addRow(new Object[]{
                    produto.getId(),
                    produto.getNome(),
                    produto.getValor(),
                    produto.getStatus()
                });
            }
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this,
                    "Erro ao listar produtos vendidos: " + erro.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new vendasVIEW().setVisible(true));
    }
}
