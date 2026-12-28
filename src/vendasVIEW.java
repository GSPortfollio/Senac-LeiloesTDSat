import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends JFrame {

    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"ID", "Nome", "Valor", "Status"}, 0
    );

    public vendasVIEW() {
        setTitle("Produtos Vendidos");
        setSize(580, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTable tabelaVendas = new JTable(modelo);
        add(new JScrollPane(tabelaVendas), BorderLayout.CENTER);
        carregarVendidos();
       
    }
   
    private void carregarVendidos() {
        modelo.setRowCount(0);
        try {
            ArrayList<ProdutosDTO> vendidos = new ProdutosDAO().listarProdutosVendidos();
            for (ProdutosDTO p : vendidos) {
                modelo.addRow(new Object[]{
                    p.getId(),
                    p.getNome(),
                    p.getValor(),
                    p.getStatus()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar vendas: " + e.getMessage());
        }
    }
    
}