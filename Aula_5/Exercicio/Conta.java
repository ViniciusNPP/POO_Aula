package Aula_5.Exercicio;

import java.util.Scanner;

public class Conta {
    public int numConta;
    protected String tipo; //Vai aceitar cc(conta corrente) ou cp(conta poupança)
    private String dono;
    private float saldo;
    private boolean status;

    Scanner r = new Scanner(System.in);

    public Conta() {
        setStatus(false);
        setSaldo(0);
    }
    
    public void abrirConta(){
        if (getStatus()) {
            System.out.println("Conta já está aberta");
            System.out.println("========================================================");
            return;
        }
        System.out.println("Tipo da conta (cc para conta corrente ou cp para conta poupança): ");
        setTipo(tipo = r.next());
        
        while(!getTipo().equals("cc") && !getTipo().equals("cp")) {

        if (getTipo().equals("cc")) {
            setSaldo(50);
        } 
        else if (getTipo().equals("cp")) {
            setSaldo(150);
        }
        else {
            System.out.println("Tipo de conta inválido, digite novamente (cc para conta corrente ou cp para conta poupança): ");
            setTipo(tipo = r.next());
            }
        }

        System.out.println("Nome do dono: ");
        setDono(dono = r.next());
        
        System.out.println("Número da conta: ");
        setNumConta(numConta = r.nextInt());
        
        setStatus(true);
    }

    public void fecharConta(){
        //Vai fechar a conta se o saldo for 0 ou se não estiver devendo
        if (getSaldo() == 0 && getStatus() == true) {
            setStatus(false);
        } 
        else if(getSaldo() < 0) {
            System.out.println("Conta não pode ser fechada, pois está devendo");
            System.out.println("========================================================");
        } 
        else if (getSaldo() > 0) {
            System.out.println("Conta não pode ser fechada, pois ainda tem saldo");
            System.out.println("========================================================");
        } else {
            System.out.println("Conta já está fechada");
            System.out.println("========================================================");
        }
    }

    public void depositar(float valor){
        //A conta deve estar aberta e o valor deve ser maior que 0
        if (getStatus() && valor > 0) {
            setSaldo(getSaldo() + valor);
            System.out.println("Deposito de R$ " + valor + " realizado com sucesso\nSaldo atual: " + getSaldo());
            System.out.println("========================================================");
        } 
        else if(valor <= 0) {
            System.out.println("Valor deve ser maior que 0");
            System.out.println("========================================================");
        }
        else {
            System.out.println("Conta fechada, não é possível depositar");
            System.out.println("========================================================");
        }
    }

    public void sacar(float valor){
        //A conta deve estar aberta e o valor deve ser menor ou igual ao saldo e maior que 0
        if (getStatus() && valor > 0 && valor <= getSaldo()) {
            setSaldo(getSaldo() - valor);
            System.out.println("Saque de R$ " + valor + " realizado com sucesso\nSaldo atual: " + getSaldo());
            System.out.println("\n========================================================");
        } 
        else if(valor <= 0) {
            System.out.println("Valor deve ser maior que 0");
            System.out.println("========================================================");
        }
        else if(valor > getSaldo()) {
            System.out.print("Valor deve ser menor ou igual ao seu saldo atual\nSaldo atual: " + getSaldo());
            System.out.println("\n========================================================");
        }
        else {
            System.out.println("Conta fechada, não é possível depositar");
            System.out.println("========================================================");
        }
    }

    public void pagarMensal(){
        //Cada vez que for chaamda, vai descontar 12 reais da conta corrente e 20 reais da conta poupança
        //A conta deve estar aberta
        if (getStatus() == true && getTipo().equals("cc")) {
            setSaldo(getSaldo() - 12);
            System.out.println("Conta de R$ 12,00 realizado com sucesso\nSaldo atual: " + getSaldo());
            System.out.println("========================================================");
        } 
        else if (getStatus() == true && getTipo().equals("cp")) {
            setSaldo(getSaldo() - 20);
            System.out.println("Conta de R$ 20,00 realizado com sucesso\nSaldo atual: " + getSaldo());
            System.out.println("========================================================");
        } 
        else {
            System.out.println("Conta fechada, não é possível pagar mensalidade");
            System.out.println("========================================================");
        }

    }

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
