package RPG.personagem;

public class Personagem {

        //Atributos
        private String nome;
        private int vida;
        private int vidaMaxima;
        private int ataque;
        private int defesa;
        private int ouro;
        private int nivel;

        //Construtor
        public Personagem(String nome, int vida, int vidaMaxima, int ataque, int defesa) {
            this.nome = nome;
            this.vida = vida;
            this.vidaMaxima = vidaMaxima;
            this.ataque = ataque;
            this.defesa = defesa;
            this.ouro = 20;
            this.nivel = 1;
        }

        //Getters retornam o valor, que antes era private
        public String getNome() {
            return nome;
        }

        public int getVida() {
                return vida;
        }

        public int getVidaMaxima() {
                return vidaMaxima;
        }

        public int getAtaque() {
                return ataque;
        }

        public int getDefesa() {
                return defesa;
        }

        public int getOuro() {
                return ouro;
        }

        public int getNivel() {
            return nivel;
        }

        public void receberDano(int dano) {

            vida = vida - dano;

            if (vida < 0) {
                vida = 0;
            }
        }

}
