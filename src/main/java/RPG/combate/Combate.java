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

        System.out.println();
        System.out.println("============================== COMBATE ==============================");
        System.out.println();

        System.out.print(jogador.getNome() + " - " + "Vida: " + jogador.getVida() + "/" + jogador.getVidaMaxima() + " - " + "Dano: " + jogador.getAtaque() + " - " + "Defesa: " + jogador.getDefesa() + " | ");
        System.out.println(monstro.getNome() + " - " + "Vida: " + monstro.getVida() + "/" + monstro.getVidaMaxima() + " - " +  "Dano: " + monstro.getAtaque() + " - " + "Defesa: " + monstro.getDefesa());
        System.out.println();
    }

    public void iniciar() {

        exibirStatus();

        while (jogador.getVida() > 0 && monstro.getVida() > 0) {

            System.out.println("Sua vez de Atacar!");
            System.out.println("O que você faz?");

            System.out.println();
            System.out.println("1 - Atacar com espada");

            System.out.println();
            System.out.print("Escolha uma opção: ");

            int escolha = console.lerInteiro();

            switch (escolha) {

                case 1:

                    int danoJogador = Math.max(0, jogador.getAtaque() - monstro.getDefesa()); //Impede valores negativos, pega o 0 e compara com a conta do dano e retorna o número maior. Se der negativo, o resultado que volta é 0

                    monstro.receberDano(danoJogador);

                    System.out.println("Você causou " + danoJogador + " de dano em " + monstro.getNome());

                    if (monstro.getVida() > 0) {

                        int danoMonstro = Math.max(0, monstro.getAtaque() - jogador.getDefesa());

                        jogador.receberDano(danoMonstro);

                        System.out.println("O monstro " + monstro.getNome() + " causou " + danoMonstro + " de dano em você");
                    }
            }

            exibirStatus();

            if (jogador.getVida() == 0) {

                System.out.println("Você perdeu");


            } else if (monstro.getVida() == 0) {

                System.out.println("Você venceu!");

            }

        }
    }
}
