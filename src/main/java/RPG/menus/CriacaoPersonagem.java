package RPG.menus;

import RPG.personagem.Personagem;
import RPG.entrada.Console;

public class CriacaoPersonagem {

    private Console console;
    public CriacaoPersonagem(Console console) {
        this.console = console;
    }

    public Personagem criarPersonagem() {


        System.out.println("\n========== Criando seu Herói ==========");

        System.out.print("\nEscolha seu Nome: ");
        String nome = console.lerTexto();

        Personagem novoPersonagem = new Personagem(nome, 100, 100, 20, 10);

        return novoPersonagem;

    }
}
