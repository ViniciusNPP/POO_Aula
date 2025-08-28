package Aula_11;

public abstract class Pessoa {
    protected String nome;
    protected int idade;
    protected String sexo;

    public final void fazerAniversario(){
        setIdade(idade++);
        System.out.printf("Parabéns %s! Feliz aniversário, agora você tem %d", getNome(), getIdade());
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public String getSexo() {
        return sexo;
    }
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
}
