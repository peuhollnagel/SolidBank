package com.eletronico.caixaeletronico;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class Saque extends AppCompatActivity {

    private EditText editValorSaque;
    private Button btConfirmarSaque;
    private Button btVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saque);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        editValorSaque = findViewById(R.id.edit_valor_saque);
        btConfirmarSaque = findViewById(R.id.bt_confirmar_saque);
        btVoltar = findViewById(R.id.bt_voltar_saque);

        btConfirmarSaque.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                realizarSaque();
            }
        });

        btVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    private void realizarSaque() {
        String valorTexto = editValorSaque.getText().toString();

        if (valorTexto.isEmpty()) {
            Toast.makeText(this, "Digite um valor!", Toast.LENGTH_SHORT).show();
            return;
        }

        double valor = Double.parseDouble(valorTexto);

        if (valor < 20) {
            Toast.makeText(this, "Valor mínimo é R$ 20,00", Toast.LENGTH_SHORT).show();
            return;
        }

        if (valor > GerenciadorTransacoes.getInstance().getSaldoAtual()) {
            Toast.makeText(this, "Saldo insuficiente!", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean sucesso = GerenciadorTransacoes.getInstance().sacar(valor);

        if (sucesso) {
            Toast.makeText(this, String.format(Locale.getDefault(), "Saque de R$ %.2f realizado!", valor), Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Erro ao realizar saque!", Toast.LENGTH_SHORT).show();
        }
    }
}
