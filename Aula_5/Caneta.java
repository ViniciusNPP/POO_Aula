package Aula_5;
public class Caneta {
    public String cor;
    public String marca;
    protected Boolean tampa;
    protected int carga;
    private float ponta;

    void status(){
        System.out.println("Cor: " + this.cor);
        System.out.println("Marca: " + this.marca);
        System.out.println("Está tampada? " + this.tampa);
        System.out.println("Ponta: " + this.ponta);
        System.out.println("Carga: " + this.carga);
    }

    public void tampar(){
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

    public Caneta(String cor, String marca, int carga, float ponta) {
        this.cor = cor;
        this.marca = marca;
        this.carga = carga;
        this.ponta = ponta;
        tampar();
    }

    public float getPonta() {
        return ponta;
    }

    public void setPonta(float ponta) {
        this.ponta = ponta;
    }
}
