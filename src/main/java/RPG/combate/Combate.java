package RPG.combate;

import RPG.entrada.Console;
import RPG.personagem.Personagem;
import RPG.personagem.Monstro;

public class Combate {

    private Personagem jogador;
    private Monstro monstro;
    private Console console;

    public Combate(Personagem jogador, Monstro monstro, Console console) {

        this.jogador = jogador;
        this.monstro = monstro;
        this.console = console;

    }

    public void exibirStatus() {

        console.limparTela();

        System.out.println("============================== COMBATE ==============================");

        System.out.println("\n" + jogador.getNome() + " - " + "Vida: " + jogador.getVida() + "/" + jogador.getVidaMaxima() + " - " + "Dano: " + jogador.getAtaque() + " - " + "Defesa: " + jogador.getDefesa());
        System.out.println(monstro.getNome() + " - " + "Vida: " + monstro.getVida() + "/" + monstro.getVidaMaxima() + " - " +  "Dano: " + monstro.getAtaque() + " - " + "Defesa: " + monstro.getDefesa());
    }

    public void iniciar() {

        exibirStatus();

        while (jogador.getVida() > 0 && monstro.getVida() > 0) {

            System.out.println("\nSua vez de Atacar!");
            System.out.println("\nO que você faz?");

            System.out.println("\n1 - Atacar com espada");

            System.out.print("\nEscolha uma opção: ");

            int escolha = console.lerInteiro();

            switch (escolha) {

                case 1:

                    int danoJogador = Math.max(0, jogador.getAtaque() - monstro.getDefesa()); //Impede valores negativos, pega o 0 e compara com a conta do dano e retorna o número maior. Se der negativo, o resultado que volta é 0

                    monstro.receberDano(danoJogador);

                    System.out.println("\nVocê causou " + danoJogador + " de dano em " + monstro.getNome());

                    if (monstro.getVida() > 0) {

                        int danoMonstro = Math.max(0, monstro.getAtaque() - jogador.getDefesa());

                        jogador.receberDano(danoMonstro);

                        System.out.println("O monstro " + monstro.getNome() + " causou " + danoMonstro + " de dano em você");

                        console.pausarTela(); // Ta dando erro de opção inválida (consertar depois)
                    }

                default:
                    console.limparTela();
                    System.out.println("\nOpção inválida!");
                    console.pausarTela();
            }

            exibirStatus();

            if (jogador.getVida() == 0) {

                System.out.println("Você perdeu");
                console.pausarTela();


            } else if (monstro.getVida() == 0) {

                System.out.println("Você venceu!");
                console.pausarTela();

            }
        }
    }
}
