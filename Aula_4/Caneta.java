package Aula_4;
public class Caneta {
    String cor;
    String marca;
    Boolean tampa;
    float ponta;
    int carga;

    void status(){
        System.out.println("Cor: " + this.cor);
        System.out.println("Marca: " + this.marca);
        System.out.println("Está tampada? " + this.tampa);
        System.out.println("Ponta: " + this.ponta);
        System.out.println("Carga: " + this.carga);
    }

    void tampar(){
        System.out.println("Caneta tampada");
        this.tampa = true;
    }

    void destampar(){
        this.tampa = false;
        System.out.println("Caneta destampada");
    }

    void escrever(){
        if (this.tampa) {
            System.out.println("Caneta tampada, não é possível escrever");
        } else {
            System.out.println("Escrevendo...");
            this.carga -= 10;
        }
    }
}
