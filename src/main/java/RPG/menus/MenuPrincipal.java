package RPG.menus;

import RPG.entrada.Console;

public class MenuPrincipal {

    private Console console;
    public MenuPrincipal(Console console) {
        this.console = console;
    }

    public int exibir() {

        console.limparTela();

        System.out.println("=============== Crônicas de Ettoria ===============");

        System.out.println("\n1 - Adentrar no Reino de Ettoria");
        System.out.println("0 - Sair");

        System.out.print("\nEscolha uma Opção: ");

        int escolha = console.lerInteiro();

        return escolha;

    }
}
