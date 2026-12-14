package RPG.mundo;

import RPG.combate.Combate;
import RPG.entrada.Console;
import RPG.monstros.Goblin;
import RPG.personagem.Monstro;
import RPG.personagem.Personagem;

public class Floresta {

    private Console console;
    public Floresta(Console console) {
        this.console = console;
    }

    public void explorar(Personagem jogador) {

        System.out.println("\n=============== FLORESTA ===============");

        System.out.println("\nVocê adentrou a floresta");
        System.out.println("Um monstro apareceu");
        System.out.println("\nO que você faz?");

        System.out.println("\n1 - Lutar");
        System.out.println("0 - Fugir de volta");

        System.out.print("\nEscolha uma opção: ");

        int escolha = console.lerInteiro();

        if (escolha == 1) {
            System.out.println("\nVocê decidiu lutar!");
            Goblin goblin = new Goblin();
            Combate combate = new Combate(jogador, goblin, console);
            combate.iniciar();

        } else if (escolha == 0) {
            System.out.println("\nVocê fugiu de volta.");
        } else {
            System.out.println("Opção inválida");
        }
    }
}
