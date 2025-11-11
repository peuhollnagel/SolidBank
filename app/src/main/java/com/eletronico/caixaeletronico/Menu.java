package com.eletronico.caixaeletronico;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.NumberFormat;
import java.util.Locale;

public class Menu extends AppCompatActivity {

    private TextView textBoasVindas;
    private TextView textSaldo;
    private Button btSaque;
    private Button btDeposito;
    private Button btTransferencia;
    private Button btHistorico;
    private Button btSair;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        textBoasVindas = findViewById(R.id.text_boas_vindas);
        textSaldo = findViewById(R.id.text_saldo);
        btSaque = findViewById(R.id.bt_saque);
        btDeposito = findViewById(R.id.bt_deposito);
        btTransferencia = findViewById(R.id.bt_transferencia);
        btHistorico = findViewById(R.id.bt_historico);
        btSair = findViewById(R.id.bt_sair);

        atualizarDados();

        btSaque.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                irParaSaque();
            }
        });

        btDeposito.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                irParaDeposito();
            }
        });

        btTransferencia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                irParaTransferencia();
            }
        });

        btHistorico.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                irParaHistorico();
            }
        });

        btSair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                realizarLogout();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        atualizarDados();
    }

    private void atualizarDados() {
        String conta = GerenciadorTransacoes.getInstance().getContaAtual();
        textBoasVindas.setText("Conta: " + conta);

        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        String saldoFormatado = formatoMoeda.format(GerenciadorTransacoes.getInstance().getSaldoAtual());
        textSaldo.setText("Saldo: " + saldoFormatado);
    }

    private void irParaSaque() {
        Intent intent = new Intent(this, Saque.class);
        startActivity(intent);
    }

    private void irParaDeposito() {
        Intent intent = new Intent(this, Deposito.class);
        startActivity(intent);
    }

    private void irParaTransferencia() {
        Intent intent = new Intent(this, Transferencia.class);
        startActivity(intent);
    }

    private void irParaHistorico() {
        Intent intent = new Intent(this, Historico.class);
        startActivity(intent);
    }

    private void realizarLogout() {
        GerenciadorTransacoes.getInstance().logout();
        Intent intent = new Intent(this, Login.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
