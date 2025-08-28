package Aula_10;

public class Funcionario extends Pessoa{
    private String setor;
    private boolean trabalhando;

    public void mudarTrabalho(){
        setTrabalhando(!trabalhando);

        if (isTrabalhando()){
            System.out.println("Funcionario está trabalhando");
        }

        else {
            System.out.println("Funcionario não está trabalhando");
        }
    }

    public String getSetor() {
        return setor;
    }
    public void setSetor(String setor) {
        this.setor = setor;
    }
    public boolean isTrabalhando() {
        return trabalhando;
    }
    public void setTrabalhando(boolean trabalhando) {
        this.trabalhando = trabalhando;
    }
}
