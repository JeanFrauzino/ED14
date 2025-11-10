public class Exercicio5 {

    public static void main(String[] args) {
        System.out.println("\n--- TESTE PROBLEMA 5: Lista Circular (Dupla) com Nó Cabeça ---");
        ListaCircularComCabeca lcc = new ListaCircularComCabeca();
        System.out.println("Lista vazia:");
        lcc.imprimir();
        
        System.out.println("Inserindo 30, 10, 20 (ordenado):");
        lcc.inserirOrdenado(30);
        lcc.inserirOrdenado(10);
        lcc.inserirOrdenado(20);
        lcc.imprimir();
        
        System.out.println("Eliminando 20...");
        lcc.eliminar(20);
        lcc.imprimir();
        
        System.out.println("Eliminando 50... " + (lcc.eliminar(50) ? "OK" : "Não encontrado"));
        lcc.imprimir();
        
        System.out.println("Eliminando 10 e 30...");
        lcc.eliminar(10);
        lcc.eliminar(30);
        lcc.imprimir();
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
 * Implementação do Problema 5: Lista Circular com "Nó Cabeça"
 * (Baseado na Figura 2 e Figura 1, esta é uma Lista *Dupla* Circular com Nó Cabeça)
 */
class ListaCircularComCabeca {
    NohDuplo cabeca; // Nó sentinela

    public ListaCircularComCabeca() {
        // Situação lista circular vazia: CABEÇA aponta para si mesma
        cabeca = new NohDuplo(-1); // Dado do nó cabeça é irrelevante
        cabeca.proximo = cabeca;
        cabeca.anterior = cabeca;
    }

    // O exercício 5 não pede métodos específicos, apenas a "implementação".
    // Adicionamos métodos básicos (inserir ordenado, eliminar, imprimir)
    // para demonstrar a estrutura.

    /**
     * Insere ordenado para manter a lógica da lista
     */
    public void inserirOrdenado(int valor) {
        NohDuplo novoNoh = new NohDuplo(valor);
        NohDuplo atual = cabeca.proximo;

        // Procura a posição correta
        while (atual != cabeca && atual.dado < valor) {
            atual = atual.proximo;
        }

        // 'atual' é o nó que ficará *depois* do novoNoh
        NohDuplo anterior = atual.anterior;

        // Conecta o novo nó
        novoNoh.proximo = atual;
        novoNoh.anterior = anterior;

        // Atualiza os vizinhos
        anterior.proximo = novoNoh;
        atual.anterior = novoNoh;
    }

    /**
     * Elimina um nó com o valor especificado
     */
    public boolean eliminar(int valor) {
        NohDuplo atual = cabeca.proximo;
        
        // Procura o nó
        while (atual != cabeca && atual.dado != valor) {
            atual = atual.proximo;
        }
        
        if (atual == cabeca) {
            return false; // Não encontrado
        }
        
        // Remove o nó (atual)
        atual.anterior.proximo = atual.proximo;
        atual.proximo.anterior = atual.anterior;
        return true;
    }

    /**
     * Imprime a lista
     */
    public void imprimir() {
        NohDuplo atual = cabeca.proximo;
        System.out.print("Lista Circ. Cabeca: [ CABEÇA <-> ");
        while (atual != cabeca) {
            System.out.print(atual.dado + " <-> ");
            atual = atual.proximo;
        }
        System.out.println("CABEÇA ]");
    }
}