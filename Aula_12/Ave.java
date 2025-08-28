package Aula_12;

public class Ave extends Animal{
    private String corPena;

    @Override
    public void alimentar() {
        System.out.println("Comendo insetos, sementes ou frutas");
        
    }

    @Override
    public void emitirSom() {
        System.out.println("Som de pássaro bonito");
        
    }

    @Override
    public void locomover() {
        System.out.println("Voando");
        
    }

    public void fazerNinho(){
        System.out.println("Construiu um ninho");
    }

    public String getCorPena() {
        return corPena;
    }

    public void setCorPena(String corPena) {
        this.corPena = corPena;
    }

    public void status(){
        System.out.println("Ave [corPena=" + corPena + ", getPeso()=" + getPeso() + ", getIdade()=" + getIdade() + ", getMembros()=" + getMembros() + "]");
    }

}
