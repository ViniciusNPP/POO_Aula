package Aula_6;

public class Encapsulamento {
    public static void main(String[] args) {
        ControleRemoto c = new ControleRemoto();

        c.ligar();
        c.abrirMenu();

        c.play();
        c.maisVolume();
        c.maisVolume();
        c.maisVolume();
        c.maisVolume();
        c.maisVolume();
        c.maisVolume();

        c.ligarMudo();
        c.maisVolume();
        c.menosVolume();
        c.desligarMudo();

        c.maisVolume();
        c.abrirMenu();
        c.mudarCanalBaixo();
        c.mudarCanalCima();
        c.mudarCanalBaixo();
        c.mudarCanalBaixo();
        c.mudarCanalBaixo();
        c.mudarCanalBaixo();
    }
    
}
