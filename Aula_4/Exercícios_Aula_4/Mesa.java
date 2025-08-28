package Aula_4.Exercícios_Aula_4;

public class Mesa {
    String cor;
    String material;
    float altura;
    float largura;
    float comprimento;
    int gavetas;
    boolean gaveta_aberta;

    void abrir_gaveta() {
        this.gaveta_aberta = true;
        System.out.println("Gaveta aberta.");
    }

    void fechar_gaveta() {
        this.gaveta_aberta = false;
        System.out.println("Gaveta fechada.");
    }
}
