package com.eletronico.caixaeletronico;

import java.util.ArrayList;

public class Usuario {
    private String conta;
    private String senha;
    private double saldo;
    private ArrayList<Transacao> transacoes;

    public Usuario(String conta, String senha, double saldoInicial) {
        this.conta = conta;
        this.senha = senha;
        this.saldo = saldoInicial;
        this.transacoes = new ArrayList<>();
    }

    public String getConta() {
        return conta;
    }

    public String getSenha() {
        return senha;
    }

    public double getSaldo() {
        return saldo;
    }

    public ArrayList<Transacao> getTransacoes() {
        return transacoes;
    }

    public boolean sacar(double valor) {
        if (valor > saldo) {
            return false;
        }
        saldo -= valor;
        transacoes.add(0, new Transacao("Saque", valor));
        return true;
    }

    public void depositar(double valor) {
        saldo += valor;
        transacoes.add(0, new Transacao("Depósito", valor));
    }

    public boolean transferir(double valor, String contaDestino) {
        if (valor > saldo) {
            return false;
        }
        saldo -= valor;
        transacoes.add(0, new Transacao("Transferência", valor, "Conta " + contaDestino));
        return true;
    }
}
