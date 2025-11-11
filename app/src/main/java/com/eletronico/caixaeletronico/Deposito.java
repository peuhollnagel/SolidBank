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

public class Deposito extends AppCompatActivity {

    private EditText editValorDeposito;
    private Button btConfirmarDeposito;
    private Button btVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deposito);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        editValorDeposito = findViewById(R.id.edit_valor_deposito);
        btConfirmarDeposito = findViewById(R.id.bt_confirmar_deposito);
        btVoltar = findViewById(R.id.bt_voltar_deposito);

        btConfirmarDeposito.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                realizarDeposito();
            }
        });

        btVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    private void realizarDeposito() {
        String valorTexto = editValorDeposito.getText().toString();

        if (valorTexto.isEmpty()) {
            Toast.makeText(this, "Digite um valor!", Toast.LENGTH_SHORT).show();
            return;
        }

        double valor = Double.parseDouble(valorTexto);

        if (valor <= 0) {
            Toast.makeText(this, "Digite um valor válido!", Toast.LENGTH_SHORT).show();
            return;
        }

        GerenciadorTransacoes.getInstance().depositar(valor);
        Toast.makeText(this, String.format(Locale.getDefault(), "Depósito de R$ %.2f realizado!", valor), Toast.LENGTH_SHORT).show();
        finish();
    }
}
