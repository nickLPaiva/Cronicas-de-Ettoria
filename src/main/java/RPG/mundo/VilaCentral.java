package RPG.mundo;

import RPG.entrada.Console;
import RPG.personagem.Personagem;

public class VilaCentral {

    private Console console;
    public VilaCentral(Console console) {
        this.console = console;
    }

    public int exibir(Personagem jogador) {

        console.limparTela();

        System.out.println("========== VILA CENTRAL ==========");

        System.out.println("\nVocê entrou na vila");
        console.pausarTela();

        console.limparTela();
        System.out.println("========== VILA CENTRAL ==========");
        System.out.println("\nEscolha para onde ir");

        System.out.println("\n1 - Ferreiro - em breve");
        System.out.println("2 - Hospedagem | 20 de Ouro - em breve");
        System.out.println("3 - Loja - em breve");

        System.out.println("0 - Sair da Vila Central");

        System.out.print("\nEscolha uma opção: ");

        int escolha = console.lerInteiro();

        return escolha;

    }
}
