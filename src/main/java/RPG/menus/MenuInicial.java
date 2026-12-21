package RPG.menus;

import RPG.entrada.Console;

public class MenuInicial {

    private Console console;
    public MenuInicial(Console console) {
        this.console = console;
    }

    public int exibir() { //Cria a função exibir

        console.limparTela();

        System.out.println("=============== Crônicas de Ettoria ===============");

        System.out.println("\n1 - Novo Jogo");

        System.out.println("0 - Sair");

        System.out.print("\nEscolha uma Opção: ");

        int escolha = console.lerInteiro();

        return escolha;
    }
}
