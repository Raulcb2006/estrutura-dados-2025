import java.util.Random;

public class Main {
    public static void main(String[] args) {
        ArvoreBinaria<Paciente> arvore = new ArvoreBinaria<>();
        Random rand = new Random();

        String[] nomes = {
            "Ana", "Bruno", "Carlos", "Diana", "Eduardo",
            "Fernanda", "Gustavo", "Helena", "Igor", "Juliana"
        };

        // Inserindo 10 pacientes com idades aleatórias
        for (int i = 0; i < 10; i++) {
            Paciente p = new Paciente(nomes[i], rand.nextInt(90) + 1); // idade 1-90
            arvore.inserir(p);
        }

        System.out.println("==== Pré-Fixado ====");
        arvore.imprimePreFixado();

        System.out.println("\n\n==== Em Ordem ====");
        arvore.imprimeEmOrdem();
    }
}
