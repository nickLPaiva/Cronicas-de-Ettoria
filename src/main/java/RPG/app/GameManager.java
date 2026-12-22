package RPG.app;

import RPG.combate.Combate;
import RPG.entrada.Console;
import RPG.menus.CriacaoPersonagem;
import RPG.menus.MenuInicial;
import RPG.menus.MenuPrincipal;
import RPG.monstros.Goblin;
import RPG.mundo.Ettoria;
import RPG.mundo.Floresta;
import RPG.personagem.Personagem;

public class GameManager {

    private Console console;
    private MenuInicial menuInicial; //Cria a variável de MenuInicial
    private CriacaoPersonagem menuCriacao;
    private MenuPrincipal menuPrincipal;
    private Floresta floresta;
    private Personagem jogador;
    private Ettoria ettoria;

    public GameManager() {

        console = new Console();
        menuInicial = new MenuInicial(console); //Declara um novo objeto da classe MainMenu com injeção de depêndencia
        menuCriacao = new CriacaoPersonagem(console);
        menuPrincipal = new MenuPrincipal(console);
        floresta = new Floresta(console);
        ettoria = new Ettoria(console);
    }

    public void iniciar() { //Cria a função iniciar

        boolean jogando = true;

        while (jogando) {

            int escolhaMenuInicial = menuInicial.exibir(); //Chama a função exibir do MainMenu junto com o int escolha

            switch (escolhaMenuInicial) {

                case 1:
                    console.limparTela();
                    jogando = false;
                    jogador = menuCriacao.criarPersonagem();
                    iniciarMenuPrincipal();
                    break;

                case 0:
                    jogando = false;
                    console.desligar();
                    break;

                default:
                    console.limparTela();
                    System.out.println("\nOpção inválida!");
                    console.pausarTela();
                    break;
            }
        }
    }

    private void iniciarMenuPrincipal() {

        boolean jogando = true;

        while(jogando) {

            int escolhaMenuPrincipal = menuPrincipal.exibir();

            switch (escolhaMenuPrincipal) {

                case 1:
                    //Ettoria
                    iniciarEttoria();
                    break;

                case 0:
                    //Sair
                    jogando = false;
                    menuInicial.exibir();
                    break;

                default:
                    console.limparTela();
                    System.out.println("\nOpção inválida!");
                    console.pausarTela();
                    break;
            }
        }
    }

    private void iniciarEttoria() {

        boolean jogando = true;

        while(jogando) {

            int escolhaEttoria = ettoria.exibir();

            switch (escolhaEttoria) {

                case 1:
                    //Vila Central
                    break;

                case 2:
                    //Floresta
                    jogando = false;
                    iniciarFloresta();
                    break;

                case 3:
                    //Status
                    jogando = false;
                    console.limparTela();
                    System.out.println("============================== " + jogador.getNome() + " ==============================");
                    System.out.println("\nVida: " + jogador.getVida() + "/" + jogador.getVidaMaxima() + " | " + "Ataque: " + jogador.getAtaque() + " | " + "Defesa: " + jogador.getDefesa() + " | " + "Ouro: " + jogador.getOuro() + " | " + "Nível: " + jogador.getNivel());
                    console.pausarTela();
                    jogando = true;
                    break;

                case 0:
                    //Sair de Ettoria
                    jogando = false;
                    menuPrincipal.exibir();
                    break;

                default:
                    console.limparTela();
                    System.out.println("\nOpção inválida!");
                    console.pausarTela();
                    break;
            }
        }
    }

    private void iniciarFloresta() {

        boolean jogando = true;

        while (jogando) {

            int escolhaFloresta = floresta.exibir(jogador);

            switch (escolhaFloresta) {

                case 1:
                    System.out.println("\nVocê decidiu lutar!");
                    console.pausarTela();
                    Goblin goblin = new Goblin();
                    Combate combate = new Combate(jogador, goblin, console);
                    jogando = false;
                    combate.iniciar();
                    iniciarMenuPrincipal();
                    break;

                case 0:
                    System.out.println("\nVocê fugiu de volta.");
                    console.pausarTela();
                    jogando = false;
                    iniciarMenuPrincipal();
                    break;

                default:
                    System.out.println("\nOpção inválida!");
                    console.pausarTela();
                    break;

            }
        }
    }
}