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

        System.out.println("\nVocê está em Ettoria.");

        System.out.println("\n1 - Ir ao ferreiro - em breve");
        System.out.println("2 - Ir para a floresta");
        System.out.println("3 - Acampar (Risco de Evento) - em breve");
        System.out.println("4 - Hospedagem (15 Ouros) - em breve");
        System.out.println("5 - Ver status");

        System.out.println("0 - Sair");

        System.out.print("\nEscolha uma Opção: ");

        int escolha = console.lerInteiro();

        return escolha;

    }
}
