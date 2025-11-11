package com.eletronico.caixaeletronico;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GerenciadorTransacoes {
    private static GerenciadorTransacoes instance;
    private static final String PREFS_NAME = "CaixaEletronicoPrefs";

    private String contaAtual;
    private Map<String, ContaUsuario> contas;
    private Context context;

    private static class ContaUsuario {
        String numeroConta;
        String senha;
        double saldo;
        ArrayList<Transacao> transacoes;

        ContaUsuario(String numeroConta, String senha, double saldoInicial) {
            this.numeroConta = numeroConta;
            this.senha = senha;
            this.saldo = saldoInicial;
            this.transacoes = new ArrayList<>();
        }
    }

    private GerenciadorTransacoes() {
        contas = new HashMap<>();
        // Contas demo pré-cadastradas
        contas.put("12345", new ContaUsuario("12345", "54321", 5000.0));
        contas.put("67890", new ContaUsuario("67890", "09876", 3000.0));
    }

    public static GerenciadorTransacoes getInstance() {
        if (instance == null) {
            instance = new GerenciadorTransacoes();
        }
        return instance;
    }

    public void inicializar(Context context) {
        this.context = context;
    }

    public boolean login(String conta, String senha) {
        ContaUsuario usuario = contas.get(conta);
        if (usuario != null && usuario.senha.equals(senha)) {
            contaAtual = conta;
            return true;
        }
        return false;
    }

    public String getContaAtual() {
        return contaAtual;
    }

    public double getSaldoAtual() {
        ContaUsuario usuario = contas.get(contaAtual);
        return usuario != null ? usuario.saldo : 0.0;
    }

    public ArrayList<Transacao> getListaTransacoes() {
        ContaUsuario usuario = contas.get(contaAtual);
        return usuario != null ? usuario.transacoes : new ArrayList<>();
    }

    public boolean sacar(double valor) {
        ContaUsuario usuario = contas.get(contaAtual);
        if (usuario == null || valor > usuario.saldo) {
            return false;
        }
        usuario.saldo -= valor;
        usuario.transacoes.add(0, new Transacao("Saque", valor));
        salvarDados();
        return true;
    }

    public void depositar(double valor) {
        ContaUsuario usuario = contas.get(contaAtual);
        if (usuario != null) {
            usuario.saldo += valor;
            usuario.transacoes.add(0, new Transacao("Depósito", valor));
            salvarDados();
        }
    }

    public boolean transferir(double valor, String contaDestino) {
        ContaUsuario usuarioOrigem = contas.get(contaAtual);
        ContaUsuario usuarioDestino = contas.get(contaDestino);

        if (usuarioOrigem == null || usuarioDestino == null) {
            return false;
        }

        if (contaDestino.equals(contaAtual)) {
            return false; // Não pode transferir para si mesmo
        }

        if (valor > usuarioOrigem.saldo) {
            return false;
        }

        usuarioOrigem.saldo -= valor;
        usuarioDestino.saldo += valor;
        usuarioOrigem.transacoes.add(0, new Transacao("Transferência enviada", valor, "Para conta " + contaDestino));
        usuarioDestino.transacoes.add(0, new Transacao("Transferência recebida", valor, "De conta " + contaAtual));
        salvarDados();
        return true;
    }

    public boolean contaValidaParaTransferencia(String conta) {
        return contas.containsKey(conta) && !conta.equals(contaAtual);
    }

    public void logout() {
        salvarDados();
        contaAtual = null;
    }

    private void salvarDados() {
        if (context == null) return;

        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        Gson gson = new Gson();
        for (Map.Entry<String, ContaUsuario> entry : contas.entrySet()) {
            String key = "conta_" + entry.getKey();
            String json = gson.toJson(entry.getValue());
            editor.putString(key, json);
        }

        editor.apply();
    }

    private void carregarDados() {
        if (context == null) return;

        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Gson gson = new Gson();

        for (String numeroConta : new String[]{"12345", "67890"}) {
            String key = "conta_" + numeroConta;
            String json = prefs.getString(key, null);
            if (json != null) {
                ContaUsuario usuario = gson.fromJson(json, ContaUsuario.class);
                contas.put(numeroConta, usuario);
            }
        }
    }

    public void resetarSaldos() {
        for (ContaUsuario usuario : contas.values()) {
            if (usuario.numeroConta.equals("12345")) {
                usuario.saldo = 5000.0;
            } else if (usuario.numeroConta.equals("67890")) {
                usuario.saldo = 3000.0;
            }
            usuario.transacoes.clear();
        }
        salvarDados();
    }
}
