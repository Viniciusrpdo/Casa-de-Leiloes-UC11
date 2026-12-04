import java.awt.BorderLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends JFrame {
    public vendasVIEW() {
        setTitle("Vendas");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"ID", "Nome", "Valor", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
        for (ProdutosDTO produto : new ProdutosDAO().listarProdutosVendidos()) {
            modelo.addRow(new Object[]{produto.getId(), produto.getNome(),
                produto.getValor(), produto.getStatus()});
        }
        JTable tabela = new JTable(modelo);
        JButton voltar = new JButton("Voltar");
        voltar.addActionListener(e -> dispose());
        add(new JLabel("Produtos vendidos", SwingConstants.CENTER), BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(voltar, BorderLayout.SOUTH);
        setSize(550, 350);
        setLocationRelativeTo(null);
    }
}
