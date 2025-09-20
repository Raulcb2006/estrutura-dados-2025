public class Paciente implements Comparable<Paciente> {
    String nome;
    String cpf; // usado para indexação
    String dataNascimento;
    String endereco;
    String telefone;
    String cartaoSus;

    public Paciente(String nome, String cpf, String dataNascimento, String endereco, String telefone, String cartaoSus) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.endereco = endereco;
        this.telefone = telefone;
        this.cartaoSus = cartaoSus;
    }

    @Override
    public int compareTo(Paciente outro) {
        return this.cpf.compareTo(outro.cpf); // ordena por CPF
    }

    @Override
    public String toString() {
        return "Paciente: " + this.nome + " | CPF: " + this.cpf;
    }
}
