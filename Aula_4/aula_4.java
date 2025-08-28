package Aula_4;
public class aula_4 {
    public static void main(String[] args) {
        Caneta c1 = new Caneta();
        c1.cor = "azul";
        c1.marca = "bic";
        c1.ponta = 0.5f;
        c1.carga = 100;

        c1.tampar();
        c1.destampar();
        c1.escrever();
        c1.status();
    }
}