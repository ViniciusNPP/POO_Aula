package Aula_12;

public class Peixe extends Animal{
    private String corEscama;

    @Override
    public void alimentar() {
        System.out.println("Comendo alga");
        
    }

    @Override
    public void emitirSom() {
        System.out.println("Glu glu glu?");
        
    }

    @Override
    public void locomover() {
        System.out.println("Nadando");
        
    }

    public void soltarBolha(){
        System.out.println("Gluuuuuuuu");
    }

    public String getCorEscama() {
        return corEscama;
    }

    public void setCorEscama(String corEscama) {
        this.corEscama = corEscama;
    }

    public void status(){
        System.out.println("Peixe [corEscama=" + corEscama + ", getPeso()=" + getPeso() + ", getIdade()=" + getIdade() + ", getMembros()=" + getMembros() + "]");
    }
}
