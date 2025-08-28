package Aula_10;

public class Professor extends Pessoa{
    private String especialidade;
    private float salario;

    public void aumento(float aumento){
        setSalario(getSalario()+aumento);

        System.out.println("Você teve um aumento de R$"+aumento);
        System.out.println("Salário atual de R$"+getSalario());
    }

    public String getEspecialidade() {
        return especialidade;
    }
    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
    public float getSalario() {
        return salario;
    }
    public void setSalario(float salario) {
        this.salario = salario;
    }
}
