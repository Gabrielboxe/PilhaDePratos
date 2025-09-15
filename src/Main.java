public class Main {
    public static void main(String[] args) {
        System.out.println("--- Criando uma Pilha de Pratos com capacidade 3 ---");
        PilhaDePratos pilha = new PilhaDePratos(3);

        System.out.println("\n--- DESAFIO EXTRA: Simulando erro de 'pilha cheia' ---");
        pilha.push(new Pratos(101, CorPrato.Azul));
        pilha.push(new Pratos(102, CorPrato.Branco));
        pilha.push(new Pratos(103, CorPrato.Preto));


        System.out.println("\nTentando adicionar um 4º prato...");
        pilha.push(new Pratos(104, CorPrato.Azul));

        System.out.println("\n--- DESAFIO EXTRA: Simulando erro de 'pilha vazia' ---");
        pilha.pop();
        pilha.pop();
        pilha.pop();


        System.out.println("\nTentando retirar um prato de uma pilha vazia...");
        pilha.pop();

        System.out.println("\n--- Finalizando a simulação ---");
        pilha.imprimirPilha();

        System.out.println("\n--- Iniciando Execução do Escopo ---");

        System.out.println("--- Criando uma Pilha de Pratos com capacidade 5 ---");
        PilhaDePratos pilha_2 = new PilhaDePratos(5);

        System.out.println("\n--- Adicionando 5 pratos à pilha ---");
        pilha_2.push(new Pratos(101, CorPrato.Azul));
        pilha_2.push(new Pratos(102, CorPrato.Branco));
        pilha_2.push(new Pratos(103, CorPrato.Preto));
        pilha_2.push(new Pratos(104, CorPrato.Azul));
        pilha_2.push(new Pratos(105, CorPrato.Preto));

        System.out.println("\n--- Prato no Topo da Pilha ---");
        Pratos pratoNoTopo = pilha_2.peek();
        if (pratoNoTopo != null) {
            System.out.println("Prato no topo: " + pratoNoTopo);
        }

        System.out.println("\n--- Retirando 2 pratos da pilha ---");
        Pratos pratoRemovido1 = pilha_2.pop();
        if (pratoRemovido1 != null) {
            System.out.println("O prato retirado foi: " + pratoRemovido1);
        }


        Pratos pratoRemovido2 = pilha_2.pop();
        if (pratoRemovido2 != null) {
            System.out.println("O prato retirado foi: " + pratoRemovido2);
        }

        System.out.println("\n--- Prato no Topo após as remoções ---");
        pratoNoTopo = pilha_2.peek();
        if (pratoNoTopo != null) {
            System.out.println("Prato no novo topo: " + pratoNoTopo);
        }

        System.out.println("\n--- Estado Final da Pilha ---");
        pilha_2.imprimirPilha();
    }
}