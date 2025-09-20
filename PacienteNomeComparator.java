import java.util.Comparator;

public class PacienteNomeComparator implements Comparator<Paciente> {
    @Override
    public int compare(Paciente p1, Paciente p2) {
        return p1.nome.compareTo(p2.nome); // ordena por Nome
    }
}
