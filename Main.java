public class Main {
    public static void main(String[] args) {
        // Criando pacientes
        Paciente p1 = new Paciente("Maria", "22233344455", "1990-05-10", "Rua A", "9999-1111", "123456");
        Paciente p2 = new Paciente("Joao", "11122233344", "1985-08-20", "Rua B", "9888-2222", "654321");
        Paciente p3 = new Paciente("Ana", "33344455566", "1995-03-15", "Rua C", "9777-3333", "789123");

        // arvore por CPF (compareTo)
        ArvoreBinaria<Paciente> arvoreCpf = new ArvoreBinaria<>();
        arvoreCpf.inserir(p1);
        arvoreCpf.inserir(p2);
        arvoreCpf.inserir(p3);

        // arvore por Nome (Comparator)
        ArvoreBinariaAlternativa<Paciente> arvoreNome = new ArvoreBinariaAlternativa<>(new PacienteNomeComparator());
        arvoreNome.inserir(p1);
        arvoreNome.inserir(p2);
        arvoreNome.inserir(p3);

        System.out.println("=== arvore por CPF (Em ordem) ===");
        arvoreCpf.imprimeEmOrdem();

        System.out.println("=== arvore por CPF (Pre-fixado) ===");
        arvoreCpf.imprimePreFixado();

        System.out.println("\n=== arvore por Nome (Em ordem) ===");
        arvoreNome.imprimeEmOrdem();

        System.out.println("=== arvore por Nome (Pre-fixado) ===");
        arvoreNome.imprimePreFixado();
    }
}
