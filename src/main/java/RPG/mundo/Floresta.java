package RPG.mundo;

import RPG.entrada.Console;
import RPG.personagem.Personagem;

public class Floresta {

    private Console console;
    public Floresta(Console console) {
        this.console = console;
    }

    public int exibir(Personagem jogador) {

        console.limparTela();

        System.out.println("=============== FLORESTA ===============");

        System.out.println("\nVocê adentrou a floresta");
        System.out.println("Um monstro apareceu");
        System.out.println("\nO que você faz?");

        System.out.println("\n1 - Lutar");
        System.out.println("0 - Fugir de volta");

        System.out.print("\nEscolha uma opção: ");

        int escolha = console.lerInteiro();

        return escolha;

    }
}
