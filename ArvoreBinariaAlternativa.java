import java.util.Comparator;

public class ArvoreBinariaAlternativa<T> {
    private NodoArvore<T> raiz;
    private Comparator<T> comparator;

    public ArvoreBinariaAlternativa(Comparator<T> comparator) {
        this.comparator = comparator;
    }

    public void inserir(T objeto) {
        this.raiz = inserirRecursivo(this.raiz, objeto);
    }

    private NodoArvore<T> inserirRecursivo(NodoArvore<T> noAtual, T objeto) {
        if (noAtual == null) return new NodoArvore<>(objeto);

        if (comparator.compare(objeto, noAtual.objeto) < 0) {
            noAtual.filhoEsquerda = inserirRecursivo(noAtual.filhoEsquerda, objeto);
        } else if (comparator.compare(objeto, noAtual.objeto) > 0) {
            noAtual.filhoDireita = inserirRecursivo(noAtual.filhoDireita, objeto);
        }
        return noAtual;
    }

    public void imprimeEmOrdem() {
        imprimeEmOrdemRecursivo(raiz);
        System.out.println();
    }

    private void imprimeEmOrdemRecursivo(NodoArvore<T> no) {
        if (no != null) {
            imprimeEmOrdemRecursivo(no.filhoEsquerda);
            System.out.print(no.objeto + " | ");
            imprimeEmOrdemRecursivo(no.filhoDireita);
        }
    }

    public void imprimePreFixado() {
        imprimePreFixadoRecursivo(raiz);
        System.out.println();
    }

    private void imprimePreFixadoRecursivo(NodoArvore<T> no) {
        if (no != null) {
            System.out.print(no.objeto + " | ");
            imprimePreFixadoRecursivo(no.filhoEsquerda);
            imprimePreFixadoRecursivo(no.filhoDireita);
        }
    }
}
