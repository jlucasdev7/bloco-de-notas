import java.util.List;

public class Main {
    public static void main(String[] args) {
        BlocoDeNotas bloco = new BlocoDeNotas();

        // Adicionando Anotacões:

        bloco.adicionandoAnotacao("Primeira Anotação: Ir Para a Academia!");
        bloco.adicionandoAnotacao("Segunda Anotação: Ir Para o Jantar!");

        System.out.println("\n--- Lista Inicial ---");
        bloco.listandoAnotacao().forEach(System.out::println);

        // Editando Anotações:

        bloco.editandoAnotacao(2,"Segunda Anotação: Tomar Banho!");

        System.out.println("\n--- Lista Após Edição ---");
        bloco.listandoAnotacao().forEach(System.out::println);

        // Deletando Anotações:

        bloco.deletandoAnotacao(1);

        System.out.println("\n--- Lista Após Deletação ---");
        bloco.listandoAnotacao().forEach(System.out::println);

        // Buscando Anotações:

        System.out.println("\n--- Buscando Por 'Banho' ---");
        List<Anotacao> resultado =  bloco.buscandoAnotacao("Banho");
        resultado.forEach(System.out::println);
    }
}
