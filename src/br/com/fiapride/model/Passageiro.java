package br.com.fiapride.model;

public class Passageiro implements Autenticavel {
    private String nome;
    private double saldo;
    private String senha;

    public Passageiro() {
    }

    public Passageiro(String nome, double saldo, String senha) {
        this.nome = nome;
        this.saldo = saldo;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public void adicionarSaldo(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public void descontarSaldo(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
        }
    }

    @Override
    public boolean fazerLogin(String senha) {
        return this.senha.equals(senha);
    }
}