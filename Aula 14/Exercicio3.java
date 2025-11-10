public class Exercicio3 {

    public static void main(String[] args) {
        System.out.println("\n--- TESTE PROBLEMA 3: Lista Circular Simples ---");
        ListaCircularSimples lcs = new ListaCircularSimples();
        
        // 3b. Inserir Esquerda Cabeça (é o mesmo que inserir no fim)
        System.out.println("\n3b. Inserindo (10, 20, 30):");
        lcs.inserirEsquerdaCabeca(10); // 10
        lcs.inserirEsquerdaCabeca(20); // 10 -> 20
        lcs.inserirEsquerdaCabeca(30); // 10 -> 20 -> 30
        lcs.imprimir();

        // 3a. Contar
        System.out.println("3a. Contagem: " + lcs.contarElementos());

        // 3c. Concatenar
        System.out.println("\n3c. Concatenar:");
        ListaCircularSimples lcs2 = new ListaCircularSimples();
        lcs2.inserirNoFim(40); lcs2.inserirNoFim(50);
        System.out.print("L1: "); lcs.imprimir();
        System.out.print("L2: "); lcs2.imprimir();
        lcs.concatenar(lcs2);
        System.out.print("Concatenada: "); lcs.imprimir();
        
        // 3e. Copiar
        System.out.println("\n3e. Copiar:");
        ListaCircularSimples copia = lcs.copiar();
        System.out.print("Cópia: "); copia.imprimir();
        
        // 3d. Intercalar
        System.out.println("\n3d. Intercalar:");
        ListaCircularSimples lcsOrd1 = new ListaCircularSimples();
        lcsOrd1.inserirNoFim(5); lcsOrd1.inserirNoFim(15);
        ListaCircularSimples lcsOrd2 = new ListaCircularSimples();
        lcsOrd2.inserirNoFim(10); lcsOrd2.inserirNoFim(20);
        System.out.print("Ord1: "); lcsOrd1.imprimir();
        System.out.print("Ord2: "); lcsOrd2.imprimir();
        ListaCircularSimples lcsInt = ListaCircularSimples.intercalarOrdenadas(lcsOrd1, lcsOrd2);
        System.out.print("Intercalada: "); lcsInt.imprimir();
    }
}

/**
 * Nó para Listas Simplesmente Encadeadas
 */
class NohSimples {
    int dado;
    NohSimples proximo;

    public NohSimples(int dado) {
        this.dado = dado;
        this.proximo = null;
    }
}

/**
 * Implementação do Problema 3: Lista Encadeada Circular (Simples)
 */
class ListaCircularSimples {
    // Usar 'ultimo' facilita inserções no início (ultimo.proximo) e fim
    NohSimples ultimo; 

    public ListaCircularSimples() {
        this.ultimo = null;
    }

    // --- Métodos Auxiliares ---
    public boolean estaVazia() {
        return ultimo == null;
    }
    
    // Insere no fim (atualiza o 'ultimo')
    public void inserirNoFim(int dado) {
        NohSimples novoNoh = new NohSimples(dado);
        if (estaVazia()) {
            ultimo = novoNoh;
            novoNoh.proximo = ultimo; // Aponta para si mesmo
        } else {
            novoNoh.proximo = ultimo.proximo; // Novo aponta para o início
            ultimo.proximo = novoNoh;       // Antigo último aponta para o novo
            ultimo = novoNoh;                // Atualiza o 'ultimo'
        }
    }
    
    public void imprimir() {
        if (estaVazia()) {
            System.out.println("Lista Circular: [ Vazia ]");
            return;
        }
        
        NohSimples atual = ultimo.proximo; // Começa no "início"
        System.out.print("Lista Circular: [ ");
        do {
            System.out.print(atual.dado + " -> ");
            atual = atual.proximo;
        } while (atual != ultimo.proximo); // Até voltar ao início
        System.out.println("(volta ao " + ultimo.proximo.dado + ") ]");
    }

    // --- Implementações do Exercício ---

    /**
     * 3a. contar o número de elementos numa lista circular
     */
    public int contarElementos() {
        if (estaVazia()) {
            return 0;
        }

        int cont = 0;
        NohSimples atual = ultimo.proximo; // Início
        do {
            cont++;
            atual = atual.proximo;
        } while (atual != ultimo.proximo);
        
        return cont;
    }

    /**
     * 3b. inserir um elemento à esquerda da cabeça da lista
     * (Isso é o mesmo que "inserir no fim", pois o último aponta para a cabeça)
     */
    public void inserirEsquerdaCabeca(int dado) {
        // Reutiliza o 'inserirNoFim'
        inserirNoFim(dado);
    }
    
    /**
     * 3c. concatenar duas listas circulares
     */
    public void concatenar(ListaCircularSimples l2) {
        if (l2.estaVazia()) {
            return;
        }
        if (this.estaVazia()) {
            this.ultimo = l2.ultimo;
            return;
        }

        // 1. Salva o início da L1 (this) e da L2
        NohSimples inicioL1 = this.ultimo.proximo;
        NohSimples inicioL2 = l2.ultimo.proximo;

        // 2. O último da L1 aponta para o início da L2
        this.ultimo.proximo = inicioL2;

        // 3. O último da L2 aponta para o início da L1
        l2.ultimo.proximo = inicioL1;

        // 4. O novo 'ultimo' da L1 é o 'ultimo' da L2
        this.ultimo = l2.ultimo;

        // Esvazia l2
        l2.ultimo = null;
    }

    /**
     * 3d. intercalar duas listas ordenadas
     */
    public static ListaCircularSimples intercalarOrdenadas(ListaCircularSimples l1, ListaCircularSimples l2) {
        ListaCircularSimples intercalada = new ListaCircularSimples();
        
        if (l1.estaVazia() && l2.estaVazia()) return intercalada;
        if (l1.estaVazia()) return l2.copiar(); // Retorna cópia da l2
        if (l2.estaVazia()) return l1.copiar(); // Retorna cópia da l1

        NohSimples atualL1 = l1.ultimo.proximo;
        NohSimples atualL2 = l2.ultimo.proximo;

        // Intercala até uma das listas acabar (voltar ao início)
        do {
            if (atualL1.dado <= atualL2.dado) {
                intercalada.inserirNoFim(atualL1.dado);
                atualL1 = atualL1.proximo;
            } else {
                intercalada.inserirNoFim(atualL2.dado);
                atualL2 = atualL2.proximo;
            }
        } while (atualL1 != l1.ultimo.proximo && atualL2 != l2.ultimo.proximo);

        // Adiciona o restante da L1
        while (atualL1 != l1.ultimo.proximo) {
            intercalada.inserirNoFim(atualL1.dado);
            atualL1 = atualL1.proximo;
        }
        
        // Adiciona o restante da L2
        while (atualL2 != l2.ultimo.proximo) {
            intercalada.inserirNoFim(atualL2.dado);
            atualL2 = atualL2.proximo;
        }

        return intercalada;
    }


    /**
     * 3e. fazer uma cópia da lista
     */
    public ListaCircularSimples copiar() {
        ListaCircularSimples copia = new ListaCircularSimples();
        if (estaVazia()) {
            return copia;
        }

        NohSimples atual = ultimo.proximo; // Início
        do {
            copia.inserirNoFim(atual.dado);
            atual = atual.proximo;
        } while (atual != ultimo.proximo);

        return copia;
    }
}