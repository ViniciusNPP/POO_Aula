package Aula_4.Exercícios_Aula_4;

public class Garrafa {
    String cor;
    String material;
    boolean tampa;
    boolean cheia;
    String liquido;

    void abrir(){
        this.tampa = false;
        System.out.println("Garrafa aberta.");
    }

    void fechar(){
        this.tampa = true;
        System.out.println("Garrafa fechada.");
    }

    void beber(){
        if (this.cheia == true && !this.tampa){
            System.out.println("Bebendo " + this.liquido);
            this.cheia = false;
        }
        else if (this.tampa){
            System.out.println("A garrafa está tampada.");
        }
        else{
            System.out.println("A garrafa está vazia.");
        }
    }
}
