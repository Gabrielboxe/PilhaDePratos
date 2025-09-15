public class PilhaDePratos {

    private Pratos[] pratos;
    private int topo;
    private int capacidade;

    public PilhaDePratos(int capacidade) {
        this.capacidade = capacidade;
        this.pratos = new Pratos[capacidade];
        this.topo = -1;
    }

    public void push(Pratos prato) {
        if (estaCheia()) {
            System.out.println("A pilha está cheia. Não é possível adicionar mais pratos.");
            return;
        }
        topo++;
        pratos[topo] = prato;
        System.out.println("Prato adicionado: " + prato);
    }

    public Pratos pop() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia. Não há pratos para retirar.");
            return null;
        }
        Pratos pratoRemovido = pratos[topo];
        pratos[topo] = null; // Limpa a referência
        topo--;
        System.out.println("Prato removido: " + pratoRemovido);
        return pratoRemovido;
    }

    public Pratos peek() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia. Não há prato no topo.");
            return null;
        }
        return pratos[topo];
    }

    public boolean estaCheia() {
        return topo == capacidade - 1;
    }

    // Método para verificar se a pilha está vazia
    public boolean estaVazia() {
        return topo == -1;
    }

    // Método auxiliar para imprimir o estado da pilha
    public void imprimirPilha() {
        if (estaVazia()) {
            System.out.println("Pilha de pratos está vazia.");
            return;
        }
        System.out.println("--- Estado da Pilha ---");
        for (int i = topo; i >= 0; i--) {
            System.out.println(pratos[i]);
        }
        System.out.println("-----------------------");
    }
}