public class Exercicio4 {
    
    public static void main(String[] args) {
        System.out.println("\n--- TESTE PROBLEMA 4: Lista Circular Dupla ---");
        ListaCircularDupla lcd = new ListaCircularDupla();
        
        // 4b. Inserir Esquerda da Cabeça
        System.out.println("\n4b. Inserir Esquerda Cabeça:");
        lcd.inserirEsquerdaCabeca(10); // Cabeça é 10
        lcd.imprimir();
        lcd.inserirEsquerdaCabeca(5); // Cabeça é 5
        lcd.imprimir();
        lcd.inserirNoFim(20); // 5 <-> 10 <-> 20
        lcd.imprimir();
        
        // 4a. Contar
        System.out.println("4a. Contagem: " + lcd.contarElementos());

        // 4c. Concatenar
        System.out.println("\n4c. Concatenar:");
        ListaCircularDupla lcd2 = new ListaCircularDupla();
        lcd2.inserirNoFim(30); lcd2.inserirNoFim(40);
        System.out.print("L1: "); lcd.imprimir();
        System.out.print("L2: "); lcd2.imprimir();
        lcd.concatenar(lcd2);
        System.out.print("Concatenada: "); lcd.imprimir();

        // 4e. Copiar
        System.out.println("\n4e. Copiar:");
        ListaCircularDupla copiaLcd = lcd.copiar();
        System.out.print("Cópia: "); copiaLcd.imprimir();

        // 4d. Intercalar
        System.out.println("\n4d. Intercalar:");
        ListaCircularDupla lcdOrd1 = new ListaCircularDupla();
        lcdOrd1.inserirNoFim(7); lcdOrd1.inserirNoFim(17);
        ListaCircularDupla lcdOrd2 = new ListaCircularDupla();
        lcdOrd2.inserirNoFim(12); lcdOrd2.inserirNoFim(22);
        System.out.print("Ord1: "); lcdOrd1.imprimir();
        System.out.print("Ord2: "); lcdOrd2.imprimir();
        ListaCircularDupla lcdInt = ListaCircularDupla.intercalarOrdenadas(lcdOrd1, lcdOrd2);
        System.out.print("Intercalada: "); lcdInt.imprimir();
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
 * Implementação do Problema 4: Lista Circular Duplamente Encadeada
 * (Repete os itens 3a a 3e)
 */
class ListaCircularDupla {
    NohDuplo cabeca; // "Cabeça" aqui é o primeiro elemento (não um sentinela)

    public ListaCircularDupla() {
        this.cabeca = null;
    }

    // --- Métodos Auxiliares ---
    public boolean estaVazia() {
        return cabeca == null;
    }

    public void inserirNoFim(int dado) {
        NohDuplo novoNoh = new NohDuplo(dado);
        if (estaVazia()) {
            cabeca = novoNoh;
            cabeca.proximo = cabeca;
            cabeca.anterior = cabeca;
        } else {
            NohDuplo ultimo = cabeca.anterior; // O último é o anterior da cabeça
            
            ultimo.proximo = novoNoh;
            novoNoh.anterior = ultimo;
            novoNoh.proximo = cabeca;
            cabeca.anterior = novoNoh;
        }
    }

    public void imprimir() {
        if (estaVazia()) {
            System.out.println("Lista Circular Dupla: [ Vazia ]");
            return;
        }
        
        NohDuplo atual = cabeca;
        System.out.print("Lista Circular Dupla: [ ");
        do {
            System.out.print(atual.dado + " <-> ");
            atual = atual.proximo;
        } while (atual != cabeca); // Até voltar à cabeça
        System.out.println("(volta ao " + cabeca.dado + ") ]");
    }

    // --- Implementações do Exercício ---

    /**
     * 4a. contar o número de elementos
     */
    public int contarElementos() {
        if (estaVazia()) {
            return 0;
        }
        int cont = 0;
        NohDuplo atual = cabeca;
        do {
            cont++;
            atual = atual.proximo;
        } while (atual != cabeca);
        return cont;
    }

    /**
     * 4b. inserir um elemento à esquerda da cabeça da lista
     * (Insere e o *novo* nó se torna a nova cabeça)
     */
    public void inserirEsquerdaCabeca(int dado) {
        NohDuplo novoNoh = new NohDuplo(dado);
        if (estaVazia()) {
            cabeca = novoNoh;
            cabeca.proximo = cabeca;
            cabeca.anterior = cabeca;
        } else {
            NohDuplo ultimo = cabeca.anterior;
            
            ultimo.proximo = novoNoh;
            novoNoh.anterior = ultimo;
            novoNoh.proximo = cabeca;
            cabeca.anterior = novoNoh;
            
            cabeca = novoNoh; // O novo nó se torna a cabeça
        }
    }

    /**
     * 4c. concatenar duas listas circulares
     */
    public void concatenar(ListaCircularDupla l2) {
        if (l2.estaVazia()) return;
        if (this.estaVazia()) {
            this.cabeca = l2.cabeca;
            return;
        }

        NohDuplo ultimoL1 = this.cabeca.anterior;
        NohDuplo ultimoL2 = l2.cabeca.anterior;
        NohDuplo inicioL2 = l2.cabeca;

        // Conecta fim da L1 com início da L2
        ultimoL1.proximo = inicioL2;
        inicioL2.anterior = ultimoL1;

        // Conecta fim da L2 com início da L1
        ultimoL2.proximo = this.cabeca;
        this.cabeca.anterior = ultimoL2;

        l2.cabeca = null; // Esvazia l2
    }

    /**
     * 4d. intercalar duas listas ordenadas
     */
    public static ListaCircularDupla intercalarOrdenadas(ListaCircularDupla l1, ListaCircularDupla l2) {
        ListaCircularDupla intercalada = new ListaCircularDupla();
        
        if (l1.estaVazia() && l2.estaVazia()) return intercalada;
        if (l1.estaVazia()) return l2.copiar();
        if (l2.estaVazia()) return l1.copiar();

        NohDuplo atualL1 = l1.cabeca;
        NohDuplo atualL2 = l2.cabeca;

        do {
            if (atualL1.dado <= atualL2.dado) {
                intercalada.inserirNoFim(atualL1.dado);
                atualL1 = atualL1.proximo;
            } else {
                intercalada.inserirNoFim(atualL2.dado);
                atualL2 = atualL2.proximo;
            }
        } while (atualL1 != l1.cabeca && atualL2 != l2.cabeca);

        while (atualL1 != l1.cabeca) {
            intercalada.inserirNoFim(atualL1.dado);
            atualL1 = atualL1.proximo;
        }
        while (atualL2 != l2.cabeca) {
            intercalada.inserirNoFim(atualL2.dado);
            atualL2 = atualL2.proximo;
        }
        
        return intercalada;
    }

    /**
     * 4e. fazer uma cópia da lista
     */
    public ListaCircularDupla copiar() {
        ListaCircularDupla copia = new ListaCircularDupla();
        if (estaVazia()) return copia;

        NohDuplo atual = cabeca;
        do {
            copia.inserirNoFim(atual.dado);
            atual = atual.proximo;
        } while (atual != cabeca);

        return copia;
    }
}