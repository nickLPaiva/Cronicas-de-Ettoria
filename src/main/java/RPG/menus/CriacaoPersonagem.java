package RPG.menus;

import RPG.personagem.Personagem;

import java.util.Scanner;

public class CriacaoPersonagem {

    public Personagem criarPersonagem() {

        Scanner scanner = new Scanner(System.in);

        System.out.println();
        System.out.println("========== Criando seu Herói ==========");

        System.out.println();
        System.out.print("Escolha seu Nome: ");
        String nome = scanner.nextLine();

        Personagem novoPersonagem = new Personagem(nome, 100, 100, 10, 5);

        return novoPersonagem;

    }
}
