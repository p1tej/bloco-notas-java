import javax.swing.*;
import java.awt.*;

public class JanelaUI extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel painelPrincipal = new JPanel(cardLayout);
    private GestorNotas gestor = new GestorNotas();

    private ListaNotasUI listaUI;
    private EditorNotaUI editorUI;

    public JanelaUI() {
        setTitle("Bloco de Notas");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 1. Criar os dois ecrãs
        listaUI = new ListaNotasUI(this, gestor);
        editorUI = new EditorNotaUI(this, gestor);

        // 2. Registá-los no CardLayout com nomes fixos
        painelPrincipal.add(listaUI, "LISTA");
        painelPrincipal.add(editorUI, "EDITOR");

        add(painelPrincipal);
    }

    public void mostrarVista(String nomeVista) {
        if (nomeVista.equals("LISTA")) {
            listaUI.atualizarLista();
        }
        cardLayout.show(painelPrincipal, nomeVista);
    }

    public void mostrarVista(String nomeVista, Nota nota) {
        if (nomeVista.equals("EDITOR") && nota != null) {
            editorUI.carregarNota(nota);
        }
        cardLayout.show(painelPrincipal, nomeVista);
    }
}
