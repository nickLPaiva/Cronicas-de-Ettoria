package RPG.app;

import RPG.menus.CriacaoPersonagem;
import RPG.menus.MainMenu;
import RPG.personagem.Personagem;

public class GameManager {

    private MainMenu menuPrincipal; //Cria a variável de MainMenu
    private CriacaoPersonagem menuCriacao;
    private Personagem jogador;

    public GameManager() {

        menuPrincipal = new MainMenu(); //Declara um novo objeto da classe MainMenu
        menuCriacao = new CriacaoPersonagem();
    }

    public void iniciar() { //Cria a função iniciar

        int escolha = menuPrincipal.exibir(); //Chama a função exibir do MainMenu junto com o int escolha
        if (escolha == 1) {
            jogador = menuCriacao.criarPersonagem();

            System.out.println("Herói criado: " + jogador.getNome());
            System.out.println("Vida: " + jogador.getVida());
            System.out.println("Ataque: " + jogador.getAtaque());
        }

    }

}
