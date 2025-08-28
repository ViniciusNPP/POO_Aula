package Aula_9;

public class Leitor {
    private String nome;
    private int idade;
    private String sexo;
    
    public Leitor(String nome, int idade, String sexo) {
        setNome(nome);
        setIdade(idade);
        setSexo(sexo);
    }

    public void FazerAniversario() {
        setIdade(getIdade()+1);
        System.out.println("Agora eu tenho "+ getIdade() + " anos!");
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
