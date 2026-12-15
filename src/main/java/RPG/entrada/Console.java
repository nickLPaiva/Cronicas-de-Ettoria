package RPG.entrada;

import java.util.Scanner;

public class Console {

    private Scanner scanner = new Scanner(System.in);

    public String lerTexto() {
        return scanner.nextLine();
    }

    public double lerDecimal() {
        return Double.parseDouble(scanner.nextLine()); //Estava deixando a quebra de linha pendente quando utilizávamos nextInt(). Ao padronizar as leituras com nextLine() e converter os valores, resolvemos o problema.
    }

    public int lerInteiro() {
        return Integer.parseInt(scanner.nextLine()); //Estava deixando a quebra de linha pendente quando utilizávamos nextInt(). Ao padronizar as leituras com nextLine() e converter os valores, resolvemos o problema.
    }

    public void desligar() {
        scanner.close();
    }
}
