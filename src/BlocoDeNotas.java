import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BlocoDeNotas {
    private final List<Anotacao> anotacoes;
    private int proximoId;

    // Construtor:

    public BlocoDeNotas() {
        this.anotacoes = new ArrayList<>();
        this.proximoId = 1;
    }

    // Métodos:

    // Adicionando Anotação:

    public void adicionandoAnotacao(String texto) {
        Anotacao novaAnotacao = new Anotacao(proximoId,texto);
        anotacoes.add(novaAnotacao);
        proximoId++;
        System.out.println("Anotação #" + novaAnotacao.getId() + " adicionada.");
    }

    // Deletando Anotação:

    public boolean deletandoAnotacao(int id) {
        for(Anotacao anotacao : anotacoes) {
            if(anotacao.getId() == id && !(anotacao.getIsRemove())) {
                anotacao.delegandoAnotacao();
                return true;
            }
        }
        return false;
    }

    // Editando Anotação:

    public boolean editandoAnotacao(int id, String novoTexto) {
        for(Anotacao anotacao : anotacoes) {
            if(anotacao.getId() == id && !(anotacao.getIsRemove())) {
                anotacao.setTexto(novoTexto);
                return true;
            }
        }
        return false;
    }


    // Buscando Anotação:

    public List<Anotacao> buscandoAnotacao(String textoBusca) {
        return anotacoes.stream()
                .filter(anotacao -> !(anotacao.getIsRemove()) && anotacao.getTexto().contains(textoBusca))
                .collect(Collectors.toList());
    }

    // Listando Anotação:

    public List<Anotacao> listandoAnotacao() {
        return anotacoes.stream()
                .filter(anotacao -> !(anotacao.getIsRemove()))
                .collect(Collectors.toList());
    }
}
