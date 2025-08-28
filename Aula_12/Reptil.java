package Aula_12;

public class Reptil extends Animal{
    private String corEscama;

    @Override
    public void alimentar() {
        System.out.println("Comendo vegetais");
        
    }

    @Override
    public void emitirSom() {
        System.out.println("Som de reptil");
        
    }

    @Override
    public void locomover() {
        System.out.println("Rastejando");
        
    }

    public String getCorEscama() {
        return corEscama;
    }

    public void setCorEscama(String corEscama) {
        this.corEscama = corEscama;
    }

    public void status(){
        System.out.println("Reptil [corEscama=" + corEscama + ", getPeso()=" + getPeso() + ", getIdade()=" + getIdade() + ", getMembros()=" + getMembros() + "]");
    }
}
