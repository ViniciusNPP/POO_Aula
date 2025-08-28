package Aula_14;

public class Vizualizacao {
    private Gafanhoto espectador;
    private Video filme;

    Vizualizacao(Gafanhoto espectador, Video filme){
        this.espectador = espectador;
        this.filme = filme;

        this.espectador.setTotAssistido(this.espectador.getTotAssistido()+1);
        this.filme.setViews((this.filme.getViews()+1));
        this.filme.setReproduzindo(true);
    }

    void avaliar(){
        this.filme.setAvaliacao(5);
    }

    void avaliar(int nota){
        filme.setAvaliacao(nota);
    }

    void avaliar(float porc){
        int tot;

        if (porc <= 20){
            tot = 3;
        } else if (porc <= 50){
            tot = 5;
        } else if (porc <= 90){
            tot = 8;
        } else {
            tot = 10;
        }

        this.filme.setAvaliacao(tot);

    }

    public Gafanhoto getEspectador() {
        return espectador;
    }

    public void setEspectador(Gafanhoto espectador) {
        this.espectador = espectador;
    }

    public Video getFilme() {
        return filme;
    }

    public void setFilme(Video filme) {
        this.filme = filme;
    }

    @Override
    public String toString() {
        return "Vizualizacao [espectador=" + espectador + ", filme=" + filme + "]";
    }
    
}
