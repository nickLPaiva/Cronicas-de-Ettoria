package RPG.app;

import RPG.entrada.Console;
import RPG.menus.CriacaoPersonagem;
import RPG.menus.MenuInicial;
import RPG.menus.MenuPrincipal;
import RPG.mundo.Floresta;
import RPG.personagem.Personagem;

public class GameManager {

    private Console console;
    private MenuInicial menuInicial; //Cria a variável de MenuInicial
    private CriacaoPersonagem menuCriacao;
    private MenuPrincipal menuPrincipal;
    private Floresta floresta;
    private Personagem jogador;

    public GameManager() {

        console = new Console();
        menuInicial = new MenuInicial(console); //Declara um novo objeto da classe MainMenu com injeção de depêndencia
        menuCriacao = new CriacaoPersonagem(console);
        menuPrincipal = new MenuPrincipal(console);
        floresta = new Floresta(console);
    }

    public void iniciar() { //Cria a função iniciar

        int escolhaMenuInicial = menuInicial.exibir(); //Chama a função exibir do MainMenu junto com o int escolha
        if (escolhaMenuInicial == 1) {
            jogador = menuCriacao.criarPersonagem();

            iniciarMenuPrincipal();
        }

    }

    private void iniciarMenuPrincipal() {

        boolean jogando = true;

        while(jogando) {

            int escolhaMenuPrincipal = menuPrincipal.exibir();

            switch (escolhaMenuPrincipal) {

                case 1:
                    //Ferreiro
                    break;

                case 2:
                    floresta.explorar(jogador);
                    break;

                case 3:
                    //Acampar
                    break;

                case 4:
                    //Hospedagem
                    break;

                case 5:
                    System.out.println();
                    System.out.println("============================== " + jogador.getNome() + " ==============================");
                    System.out.println();
                    System.out.println("Vida: " + jogador.getVida() + "/" + jogador.getVidaMaxima() + " | " + "Ataque: " + jogador.getAtaque() + " | " + "Defesa: " + jogador.getDefesa() + " | " + "Ouro: " + jogador.getOuro() + " | " + "Nível: " + jogador.getNivel());
                    break;

                case 0:
                    //Sair
                    jogando = false;
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

            if (jogando == false) {
                menuInicial.exibir();
            }

        }

    }

}
