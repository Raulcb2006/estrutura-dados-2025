public class Paciente implements Comparable<Paciente> {
    private String nome;
    private int idade;

    public Paciente(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    @Override
    public int compareTo(Paciente outro) {
        // Ordenação por idade
        return Integer.compare(this.idade, outro.idade);

        // Se preferir por nome, basta trocar:
        // return this.nome.compareTo(outro.nome);
    }

    @Override
    public String toString() {
        return nome + " (" + idade + " anos)";
    }
}
