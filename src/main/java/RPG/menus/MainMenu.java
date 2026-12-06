package RPG.menus;

import java.util.Scanner;

public class MainMenu {
    public int exibir() { //Cria a função exibir

        Scanner scanner = new Scanner(System.in);

        System.out.println("========== Crônicas de Ettoria ==========");

        System.out.println();
        System.out.println("1 - Novo Jogo");

        System.out.println("3 - Sair");
        System.out.println();

        System.out.print("Escolha uma Opção: ");

        int escolha = scanner.nextInt();

        switch (escolha) {

                case '1':
                    System.out.println("Indo...");
                    break;

                case '3':
                    System.out.println("Saindo...");
                    scanner.close();
                    break;

            }
        return escolha;
    }
}
