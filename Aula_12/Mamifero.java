package Aula_12;

public class Mamifero extends Animal{
    private String corPelo;
    
    @Override
    public void alimentar() {
        System.out.println("Mamando");
    }
    
    @Override
    public void emitirSom() {
        System.out.println("Som de mamífero");
    }
    
    @Override
    public void locomover() {
        System.out.println("Correndo");
    }

    public String getCorPelo() {
        return corPelo;
    }
    
    public void setCorPelo(String corPelo) {
        this.corPelo = corPelo;
    }

    public void status(){
        System.out.println("Mamifero [corPelo=" + corPelo + ", getPeso()=" + getPeso() + ", getIdade()=" + getIdade() + ", getMembros()=" + getMembros() + "]");
    }
}
