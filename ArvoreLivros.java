package trabalhoestruturadedados;

public class ArvoreLivros {

    private No raiz;

    // INSERIR
    public void inserir(Livro livro) {
        raiz = inserir(raiz, livro);
    }

    private No inserir(No no, Livro livro) {

        if (no == null) {
            return new No(livro);
        }

        if (livro.titulo.compareToIgnoreCase(no.livro.titulo) < 0) {
            no.esquerda = inserir(no.esquerda, livro);
        } else {
            no.direita = inserir(no.direita, livro);
        }

        return no;
    }

    // BUSCAR
    public Livro buscar(String titulo) {
        return buscar(raiz, titulo);
    }
    
    private Livro buscar(No no, String titulo) {

        if (no == null) {
            return null;
        }

        if (titulo.equalsIgnoreCase(no.livro.titulo)) {
            return no.livro;
        }

        if (titulo.compareToIgnoreCase(no.livro.titulo) < 0) {
            return buscar(no.esquerda, titulo);
        }

        return buscar(no.direita, titulo);
    }
  

    // EM ORDEM
    public void emOrdem(No no) {

        if (no != null) {
            emOrdem(no.esquerda);
            System.out.println(no.livro);
            emOrdem(no.direita);
        }
    }

    public void emOrdem() {
        emOrdem(raiz);
    }

    // PRÉ ORDEM
    public void preOrdem(No no) {

        if (no != null) {
            System.out.println(no.livro);
            preOrdem(no.esquerda);
            preOrdem(no.direita);
        }
    }

    public void preOrdem() {
        preOrdem(raiz);
    }

    // PÓS ORDEM
    public void posOrdem(No no) {

        if (no != null) {
            posOrdem(no.esquerda);
            posOrdem(no.direita);
            System.out.println(no.livro);
        }
    }

    public void posOrdem() {
        posOrdem(raiz);
    }
    
    //REMOVER
    public void remover(String titulo) {
        raiz = remover(raiz, titulo);
    }
    private No remover(No no, String titulo) {

        if (no == null) {
            return null;
        }

        if (titulo.compareToIgnoreCase(no.livro.titulo) < 0) {
            no.esquerda = remover(no.esquerda, titulo);
        } else if (titulo.compareToIgnoreCase(no.livro.titulo) > 0) {
            no.direita = remover(no.direita, titulo);
        } else {

            if (no.esquerda == null && no.direita == null) {
                return null;
            }

            if (no.esquerda == null) {
                return no.direita;
            }

            if (no.direita == null) {
                return no.esquerda;
            }

            No menor = menorValor(no.direita);

            no.livro = menor.livro;

            no.direita = remover(no.direita, menor.livro.titulo);
        }

        return no;
    }
    private No menorValor(No no) {

        while (no.esquerda != null) {
            no = no.esquerda;
        }

        return no;
    }
}
