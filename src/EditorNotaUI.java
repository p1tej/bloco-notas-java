import javax.swing.*;
import java.awt.*;

public class EditorNotaUI extends JPanel {
    private JanelaUI janela;
    private GestorNotas gestor;
    private Nota notaAtual;

    private JTextField txtTitulo;
    private JTextArea txtConteudo;

    public EditorNotaUI(JanelaUI janela, GestorNotas gestor) {
        this.janela = janela;
        this.gestor = gestor;
        setLayout(new BorderLayout());

        // 1. Barra superior
        JPanel barraTopo = new JPanel(new BorderLayout());
        JButton btnVoltar = new JButton("< Voltar");

        txtTitulo = new JTextField();
        JButton btnGuardar = new JButton("Guardar");

        barraTopo.add(btnVoltar, BorderLayout.WEST);
        barraTopo.add(txtTitulo, BorderLayout.CENTER);
        barraTopo.add(btnGuardar, BorderLayout.EAST);
        add(barraTopo, BorderLayout.NORTH);

        // 2. Área de texto central
        txtConteudo = new JTextArea();
        add(new JScrollPane(txtConteudo), BorderLayout.CENTER);

        btnVoltar.addActionListener(e -> {
            janela.mostrarVista("LISTA");
        });

        btnGuardar.addActionListener(e -> {
            String novoTitulo = txtTitulo.getText().trim();
            String novoConteudo = txtConteudo.getText();

            if (!notaAtual.getTitulo().equals(novoTitulo)) {
                gestor.eliminarNota(notaAtual.getTitulo());
            }
            notaAtual.setTitulo(novoTitulo);
            notaAtual.setConteudo(novoConteudo);
            gestor.guardarNota(notaAtual);
        });
    }

    public void carregarNota(Nota nota) {
        this.notaAtual = nota;
        txtTitulo.setText(nota.getTitulo());
        txtConteudo.setText(nota.getConteudo());
    }
}
