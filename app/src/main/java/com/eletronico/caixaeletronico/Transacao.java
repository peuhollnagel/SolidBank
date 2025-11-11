package com.eletronico.caixaeletronico;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Transacao {
    private String tipo;
    private double valor;
    private String data;
    private String destino;

    public Transacao(String tipo, double valor) {
        this.tipo = tipo;
        this.valor = valor;
        this.data = getDataHoraAtual();
        this.destino = "";
    }

    public Transacao(String tipo, double valor, String destino) {
        this.tipo = tipo;
        this.valor = valor;
        this.data = getDataHoraAtual();
        this.destino = destino;
    }

    private String getDataHoraAtual() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
        return sdf.format(new Date());
    }

    public String getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    public String getData() {
        return data;
    }

    public String getDestino() {
        return destino;
    }

    public String getDescricao() {
        if (destino.isEmpty()) {
            return tipo;
        } else {
            return tipo + " → " + destino;
        }
    }
}
