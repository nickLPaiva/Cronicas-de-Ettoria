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

        System.out.println();
        System.out.println("=============== FLORESTA ===============");

        System.out.println();
        System.out.println("Você adentrou a floresta");
        System.out.println("Um monstro apareceu");
        System.out.println();
        System.out.println("O que você faz?");

        System.out.println();
        System.out.println("1 - Lutar");
        System.out.println("0 - Fugir de volta");

        System.out.println();
        System.out.print("Escolha uma opção: ");

        int escolha = console.lerInteiro();

        if (escolha == 1) {
            System.out.println();
            System.out.println("Você decidiu lutar!");
            Goblin goblin = new Goblin();
            Combate combate = new Combate(jogador, goblin, console);
            combate.iniciar();

        } else if (escolha == 0) {
            System.out.println();
            System.out.println("Você fugiu de volta.");
        } else {
            System.out.println("Opção inválida");
        }
    }
}
