public class Exercicio1 {

    public static void main(String[] args) {
        System.out.println("--- TESTE PROBLEMA 1: Lista Duplamente Encadeada ---");
        
        // 1a. Concatenar
        System.out.println("\n1a. Concatenar:");
        ListaDuplamenteEncadeada lA = new ListaDuplamenteEncadeada();
        lA.inserirNoFim(1); lA.inserirNoFim(2);
        ListaDuplamenteEncadeada lB = new ListaDuplamenteEncadeada();
        lB.inserirNoFim(3); lB.inserirNoFim(4);
        lA.imprimir(); lB.imprimir();
        lA.concatenar(lB);
        System.out.print("Resultado: "); lA.imprimir();

        // 1b. Separar
        System.out.println("\n1b. Separar:");
        ListaDuplamenteEncadeada lC = new ListaDuplamenteEncadeada();
        lC.inserirNoFim(10); lC.inserirNoFim(20); lC.inserirNoFim(30); lC.inserirNoFim(40); lC.inserirNoFim(50);
        System.out.print("Original: "); lC.imprimir();
        ListaDuplamenteEncadeada lD = lC.separar();
        System.out.print("Metade 1: "); lC.imprimir();
        System.out.print("Metade 2: "); lD.imprimir();

        // 1c. Intercalar
        System.out.println("\n1c. Intercalar Ordenadas:");
        ListaDuplamenteEncadeada lOrd1 = new ListaDuplamenteEncadeada();
        lOrd1.inserirNoFim(5); lOrd1.inserirNoFim(15); lOrd1.inserirNoFim(25);
        ListaDuplamenteEncadeada lOrd2 = new ListaDuplamenteEncadeada();
        lOrd2.inserirNoFim(10); lOrd2.inserirNoFim(20); lOrd2.inserirNoFim(30);
        lOrd1.imprimir(); lOrd2.imprimir();
        ListaDuplamenteEncadeada lInt = ListaDuplamenteEncadeada.intercalarOrdenadas(lOrd1, lOrd2);
        System.out.print("Intercalada: "); lInt.imprimir();
    }
}

/**
 * Nó para Listas Duplamente Encadeadas
 */
class NohDuplo {
    int dado;
    NohDuplo proximo;
    NohDuplo anterior;

    public NohDuplo(int dado) {
        this.dado = dado;
        this.proximo = null;
        this.anterior = null;
    }
}

/**
 * Implementação do Problema 1: Lista Duplamente Encadeada
 */
class ListaDuplamenteEncadeada {
    NohDuplo inicio;
    NohDuplo fim;

    public ListaDuplamenteEncadeada() {
        this.inicio = null;
        this.fim = null;
    }

    // --- Métodos Auxiliares ---
    public void inserirNoFim(int dado) {
        NohDuplo novoNoh = new NohDuplo(dado);
        if (fim == null) {
            inicio = novoNoh;
            fim = novoNoh;
        } else {
            fim.proximo = novoNoh;
            novoNoh.anterior = fim;
            fim = novoNoh;
        }
    }

    public void imprimir() {
        NohDuplo atual = inicio;
        System.out.print("Lista: [ ");
        while (atual != null) {
            System.out.print(atual.dado + " <-> ");
            atual = atual.proximo;
        }
        System.out.println("null ]");
    }

    public int getTamanho() {
        int tamanho = 0;
        NohDuplo atual = inicio;
        while (atual != null) {
            tamanho++;
            atual = atual.proximo;
        }
        return tamanho;
    }

    // --- Implementações do Exercício ---

    /**
     * 1a. Um método para concatenar duas listas.
     */
    public void concatenar(ListaDuplamenteEncadeada lista2) {
        if (lista2.inicio == null) {
            return; // Não há nada a concatenar
        }

        if (this.inicio == null) {
            // Lista atual está vazia
            this.inicio = lista2.inicio;
            this.fim = lista2.fim;
        } else {
            // Conecta o fim da lista 'this' com o início da 'lista2'
            this.fim.proximo = lista2.inicio;
            lista2.inicio.anterior = this.fim;
            
            // Atualiza o fim da lista 'this'
            this.fim = lista2.fim;
        }
        
        // Esvazia a lista 2
        lista2.inicio = null;
        lista2.fim = null;
    }

    /**
     * 1b. Um método que separa uma lista em duas novas listas.
     * (Divide 'this' ao meio e retorna a segunda metade)
     */
    public ListaDuplamenteEncadeada separar() {
        ListaDuplamenteEncadeada segundaMetade = new ListaDuplamenteEncadeada();
        
        if (this.inicio == null) {
            return segundaMetade; // Vazia
        }

        int tamanho = this.getTamanho();
        if (tamanho < 2) {
            return segundaMetade; // Não há o que separar
        }

        int meio = tamanho / 2;
        NohDuplo atual = this.inicio;

        // Caminha até o nó ANTERIOR ao ponto de corte
        for (int i = 0; i < meio - 1; i++) {
            atual = atual.proximo;
        }

        // Configura a nova lista (segundaMetade)
        segundaMetade.inicio = atual.proximo;
        segundaMetade.fim = this.fim;
        segundaMetade.inicio.anterior = null; // Início da nova lista

        // Atualiza a lista 'this'
        this.fim = atual;
        this.fim.proximo = null;

        return segundaMetade;
    }

    /**
     * 1c. Um método para intercalar duas listas ordenadas em uma lista ordenada
     */
    public static ListaDuplamenteEncadeada intercalarOrdenadas(ListaDuplamenteEncadeada l1, ListaDuplamenteEncadeada l2) {
        
        ListaDuplamenteEncadeada listaIntercalada = new ListaDuplamenteEncadeada();
        NohDuplo atualL1 = l1.inicio;
        NohDuplo atualL2 = l2.inicio;

        while (atualL1 != null && atualL2 != null) {
            if (atualL1.dado <= atualL2.dado) {
                listaIntercalada.inserirNoFim(atualL1.dado);
                atualL1 = atualL1.proximo;
            } else {
                listaIntercalada.inserirNoFim(atualL2.dado);
                atualL2 = atualL2.proximo;
            }
        }

        // Adiciona o restante da L1
        while (atualL1 != null) {
            listaIntercalada.inserirNoFim(atualL1.dado);
            atualL1 = atualL1.proximo;
        }

        // Adiciona o restante da L2
        while (atualL2 != null) {
            listaIntercalada.inserirNoFim(atualL2.dado);
            atualL2 = atualL2.proximo;
        }

        return listaIntercalada;
    }
}