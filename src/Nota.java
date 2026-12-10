public class Nota {
    private String titulo;
    private String conteudo;

    public Nota(String titulo, String conteudo){
        this.titulo = titulo;
        this.conteudo = conteudo;
    }

    public String getTitulo(){
        return titulo;
    }

    public String getConteudo(){
        return conteudo;
    }

    public void setTitulo(String t){
        this.titulo = t;
    }

    public void setConteudo(String c){
        this.conteudo = c;
    }
}
