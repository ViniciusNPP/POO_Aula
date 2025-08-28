package Aula_13;

public class Aula_13 {
    public static void main(String[] args) {
        Cachorro c = new Cachorro(8, 30, 4);

        c.reagir("agradavel");
        c.reagir("vai apanhar hein!");
        c.reagir(16, 0);
        c.reagir(false);
        c.reagir();
    }
}
