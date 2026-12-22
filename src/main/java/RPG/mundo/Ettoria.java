package RPG.mundo;

import RPG.entrada.Console;

public class Ettoria {

    private Console console;
    public Ettoria(Console console) {
        this.console = console;
    }

    public int exibir() {

        console.limparTela();

        System.out.println("=============== Ettoria ===============");

        System.out.println("\nVocê está no Reino de Ettoria.");

        System.out.println("\n1 - Ir à Vila Central");
        System.out.println("2 - Ir para a floresta");
        System.out.println("3 - Ver status");

        System.out.println("0 - Sair");

        System.out.print("\nEscolha uma Opção: ");

        int escolha = console.lerInteiro();

        return escolha;

    }
}
