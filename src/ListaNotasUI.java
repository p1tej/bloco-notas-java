import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ListaNotasUI extends JPanel {
    private JanelaUI janela;
    private GestorNotas gestor;
    private JPanel painelCartoes;

    public ListaNotasUI(JanelaUI janela, GestorNotas gestor) {
        this.janela = janela;
        this.gestor = gestor;
        setLayout(new BorderLayout());

        // Zona central onde ficam os cartões empilhados
        painelCartoes = new JPanel();
        painelCartoes.setLayout(new BoxLayout(painelCartoes, BoxLayout.Y_AXIS));
        add(new JScrollPane(painelCartoes), BorderLayout.CENTER);

        // Botão no fundo/canto para criar nota
        JButton btnNova = new JButton("+ Nova Nota");
        btnNova.addActionListener(e -> criarNovaNota());
        add(btnNova, BorderLayout.SOUTH);

        atualizarLista();
    }

    public void atualizarLista() {
        painelCartoes.removeAll();
        for (Nota nota : gestor.listarNotas()) {
            painelCartoes.add(criarCartao(nota));
        }
        painelCartoes.revalidate();
        painelCartoes.repaint();
    }

    private JPanel criarCartao(Nota nota) {
        JPanel cartao = new JPanel(new BorderLayout());
        cartao.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Margem interna

        // 1. Título da nota à esquerda/centro
        JLabel lblTitulo = new JLabel(nota.getTitulo());
        cartao.add(lblTitulo, BorderLayout.CENTER);

        // 2. Botão eliminar à direita
        JButton btnElim = new JButton("X");
        btnElim.addActionListener(e -> {
            gestor.eliminarNota(nota.getTitulo());
            atualizarLista(); // Atualiza o ecrã após apagar!
        });
        cartao.add(btnElim, BorderLayout.EAST);

        // 3. Clique no cartão para abrir o editor
        cartao.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                janela.mostrarVista("EDITOR", nota);
            }
        });

        return cartao;
    }

    private void criarNovaNota() {
        String titulo = JOptionPane.showInputDialog("Título da nota");
        if (titulo != null && !titulo.trim().isEmpty()) {
            gestor.guardarNota(new Nota(titulo.trim(), ""));
            atualizarLista();
        } else if (titulo != null){
            JOptionPane.showMessageDialog(this, "A nota tem de ter um título.");
        }
    }
}
