package treinopoo;

public class Conta {
    private int numeroConta;
    private String titular;
    private double saldo;

    public Conta(int numeroConta, String titular, double saldo) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = saldo;
    }


    public void depositar(double valor) {
       if (valor > 0) {
           saldo += valor;
           System.out.println("Depositado com sucesso!");
       } else  {
           System.out.println("Valor de depósito invalido!");
       }

    }
        public void sacar(double valor) {
            if (valor > 0 && valor <= saldo) {
                saldo -= valor;
                System.out.printf("Saque de R$ %.2f%n realizado com sucesso", valor);
            } else{
                System.out.println("Saque invalido!");
            }
        }

        public void consultarSaldo() {
        System.out.printf("Saldo atual: R$ %.2f%n ", saldo);
        }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}