package RPG.app;

import RPG.menus.MainMenu;

public class GameManager {

    private MainMenu menuPrincipal; //Cria a variável de MainMenu

    public GameManager() {

        menuPrincipal = new MainMenu(); //Declara um novo objeto da classe MainMenu
    }

    public void iniciar() { //Cria a função iniciar

        menuPrincipal.exibir(); //Chama a função exibir do MainMenu

    }

}
