import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class GestorNotas {
    private final Path pastaNotas = Paths.get("notas");

    public GestorNotas() {
        try {
            Files.createDirectories(pastaNotas);
        } catch (IOException e) {
            System.err.println("Erro ao criar pasta: " + e.getMessage());
        }
    }

    public void guardarNota(Nota nota) {
        Path ficheiro = pastaNotas.resolve(nota.getTitulo() + ".txt");
        try {
            Files.writeString(ficheiro, nota.getConteudo());
        } catch (IOException e) {
            System.err.println("Erro ao guardar nota: " + e.getMessage());
        }
    }

public void eliminarNota(String titulo) {
        Path ficheiro = pastaNotas.resolve(titulo + ".txt");
        try {
            Files.deleteIfExists(ficheiro);
        } catch (IOException e) {
            System.err.println("Erro ao eliminar nota: " + e.getMessage());
        }
    }

    public List<Nota> listarNotas() {
        List<Nota> notas = new ArrayList<>();

        try (var caminhos = Files.list(pastaNotas)) {
            for (Path caminho : caminhos.toList()) {
                String ficheiro = caminho.getFileName().toString();

                // Ignora ficheiros que não sejam .txt
                if (ficheiro.endsWith(".txt")) {
                    String titulo = ficheiro.substring(0, ficheiro.length() - 4);
                    String conteudo = Files.readString(caminho);

                    notas.add(new Nota(titulo, conteudo));
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao listar as notas: " + e.getMessage());
        }

        return notas;
    }
}
