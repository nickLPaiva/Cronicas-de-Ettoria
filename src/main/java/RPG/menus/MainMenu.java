package RPG.menus;

import java.util.Scanner;

public class MainMenu {
    public static void exibir() { //Cria a função exibir

        Scanner scanner = new Scanner(System.in);

        int escolha = 0;
        while (escolha != 1 || escolha != 2 || escolha != 3) { //Repete se a função for inválida e para se for válida

            System.out.println("========== Crônicas de Ettoria ==========");

            System.out.println();
            System.out.println("1 - Novo Jogo");

            System.out.println("3 - Sair");
            System.out.println();

            System.out.print("Escolha uma Opção: ");

            escolha = scanner.next().charAt(0);

            switch (escolha) {

                case '1':
                    System.out.println("Novo Jogo");
                    scanner.close();
                    break;

                case '3':
                    System.out.println("Saindo...");
                    scanner.close();
                    break;

                default:
                    if (escolha != 1 && escolha != 3) {
                        System.out.println("Opção inválida!");
                        System.out.println();
                        break;
                    }
            }
        }
    }
}
