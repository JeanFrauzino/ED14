public class Exercicio2 {

    public static void main(String[] args) {
        System.out.println("\n--- TESTE PROBLEMA 2: Lista Dupla com Nó Cabeça ---");
        ListaDuplaComCabeca lCab = new ListaDuplaComCabeca();
        lCab.imprimir();
        
        System.out.println("Inserindo 10, 20, 30...");
        lCab.inserir(10);
        lCab.inserir(20);
        lCab.inserir(30);
        lCab.imprimir();
        
        System.out.println("Buscando 20... " + (lCab.buscar(20) != null ? "Encontrado" : "Não Encontrado"));
        System.out.println("Buscando 99... " + (lCab.buscar(99) != null ? "Encontrado" : "Não Encontrado"));
        
        System.out.println("Eliminando 20...");
        lCab.eliminar(20);
        lCab.imprimir();
        
        System.out.println("Eliminando 40... " + (lCab.eliminar(40) ? "Eliminado" : "Não encontrado"));
        lCab.imprimir();
        
        System.out.println("Eliminando 10 e 30...");
        lCab.eliminar(10);
        lCab.eliminar(30);
        lCab.imprimir();
    }
}

/**
 * Nó para Listas Duplamente Encadeadas
 * (Reutilizado do Exercício 1)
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
 * Implementação do Problema 2: Lista Dupla com "Nó Cabeça"
 * (Implementada como circular, conforme figura 1)
 */
class ListaDuplaComCabeca {
    NohDuplo cabeca; // Nó sentinela

    public ListaDuplaComCabeca() {
        // O nó cabeça aponta para o "primeiro" (proximo)
        // e o "último" (anterior)
        // Quando vazia, aponta para si mesma.
        cabeca = new NohDuplo(-1); // Dado do nó cabeça é irrelevante
        cabeca.proximo = cabeca;
        cabeca.anterior = cabeca;
    }

    /**
     * 2. Implemente métodos para busca
     */
    public NohDuplo buscar(int valor) {
        NohDuplo atual = cabeca.proximo; // Começa no primeiro elemento real
        while (atual != cabeca) { // Termina quando volta ao nó cabeça
            if (atual.dado == valor) {
                return atual;
            }
            atual = atual.proximo;
        }
        return null; // Não encontrado
    }

    /**
     * 2. Implemente métodos para ... inserção
     * (Vamos implementar como "inserir no fim" para simplicidade)
     */
    public void inserir(int valor) {
        NohDuplo novoNoh = new NohDuplo(valor);
        
        // O "fim" da lista é 'cabeca.anterior'
        NohDuplo ultimo = cabeca.anterior;

        // Conecta o novo nó
        novoNoh.proximo = cabeca;
        novoNoh.anterior = ultimo;

        // Atualiza os vizinhos
        ultimo.proximo = novoNoh;
        cabeca.anterior = novoNoh;
    }

    /**
     * 2. Implemente métodos para ... eliminação
     */
    public boolean eliminar(int valor) {
        NohDuplo nohParaEliminar = buscar(valor);

        if (nohParaEliminar == null) {
            return false; // Elemento não existe
        }

        // Remove o nó "pulando" ele
        NohDuplo anterior = nohParaEliminar.anterior;
        NohDuplo proximo = nohParaEliminar.proximo;

        anterior.proximo = proximo;
        proximo.anterior = anterior;

        // Opcional: limpar ponteiros do nó removido
        nohParaEliminar.proximo = null;
        nohParaEliminar.anterior = null;
        
        return true;
    }

    // --- Método Auxiliar ---
    public void imprimir() {
        NohDuplo atual = cabeca.proximo;
        System.out.print("Lista com Cabeça: [ CABEÇA <-> ");
        while (atual != cabeca) {
            System.out.print(atual.dado + " <-> ");
            atual = atual.proximo;
        }
        System.out.println("CABEÇA ]");
    }
}