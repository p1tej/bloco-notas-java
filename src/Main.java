import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JanelaUI janela = new JanelaUI();
            janela.setVisible(true);
        });
    }
}
