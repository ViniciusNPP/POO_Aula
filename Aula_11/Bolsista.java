package Aula_11;

public class Bolsista extends Aluno{
    private float bolsa;
    
    public void renovarBolsa(){
        System.out.println("Bolsa renovada de "+this.nome);
    }

    @Override
    public void pagarMensalidade(){
        System.out.println("Pagamento feito com maior facilidade!");
    }

    public float getBolsa() {
        return bolsa;
    }

    public void setBolsa(float bolsa) {
        this.bolsa = bolsa;
    }

}
