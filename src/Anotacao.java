import java.time.LocalDateTime;
import java.util.Objects;

public class Anotacao {
    private final int id;
    private String texto;
    private  final LocalDateTime dataDeCriacao;
    private boolean isRemove;

    // Construtor:

    public Anotacao(int id, String texto) {
        this.id = id;
        this.texto = texto;
        this.dataDeCriacao = LocalDateTime.now();
        isRemove = false;
    }

    // Getters e Setters:

    public int getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }

    public LocalDateTime getDataDeCriacao() {
        return dataDeCriacao;
    }

    public boolean getIsRemove() {
        return isRemove;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    // Método de Delegação:

    public void delegandoAnotacao() {
        this.isRemove = true;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Data: " + dataDeCriacao.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")) +
                " | Texto: " + texto +
                (!(isRemove) ? "" : " [DELETADA]");
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Anotacao anotacoes)) return false;
        return Objects.equals(id, anotacoes.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
