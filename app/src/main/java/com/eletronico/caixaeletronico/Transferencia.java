package com.eletronico.caixaeletronico;

import android.app.AlertDialog;
import android.content.DialogInterface;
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

public class Transferencia extends AppCompatActivity {

    private EditText editContaDestino;
    private EditText editValorTransferencia;
    private Button btConfirmarTransferencia;
    private Button btVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transferencia);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        editContaDestino = findViewById(R.id.edit_conta_destino);
        editValorTransferencia = findViewById(R.id.edit_valor_transferencia);
        btConfirmarTransferencia = findViewById(R.id.bt_confirmar_transferencia);
        btVoltar = findViewById(R.id.bt_voltar_transferencia);

        btConfirmarTransferencia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                validarTransferencia();
            }
        });

        btVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    private void validarTransferencia() {
        String contaDestino = editContaDestino.getText().toString().trim();
        String valorTexto = editValorTransferencia.getText().toString();

        if (contaDestino.isEmpty() || valorTexto.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!GerenciadorTransacoes.getInstance().contaValidaParaTransferencia(contaDestino)) {
            Toast.makeText(this, "Conta não encontrada!", Toast.LENGTH_SHORT).show();
            return;
        }

        double valor = Double.parseDouble(valorTexto);

        if (valor <= 0) {
            Toast.makeText(this, "Digite um valor válido!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (valor > GerenciadorTransacoes.getInstance().getSaldoAtual()) {
            Toast.makeText(this, "Saldo insuficiente!", Toast.LENGTH_SHORT).show();
            return;
        }

        mostrarDialogoConfirmacao(valor, contaDestino);
    }

    private void mostrarDialogoConfirmacao(final double valor, final String contaDestino) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirmar Transferência");
        builder.setMessage(String.format(Locale.getDefault(),
            "Deseja transferir R$ %.2f para a conta %s?", valor, contaDestino));

        builder.setPositiveButton("SIM", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                realizarTransferencia(valor, contaDestino);
            }
        });

        builder.setNegativeButton("NÃO", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        builder.create().show();
    }

    private void realizarTransferencia(double valor, String contaDestino) {
        boolean sucesso = GerenciadorTransacoes.getInstance().transferir(valor, contaDestino);

        if (sucesso) {
            Toast.makeText(this, "Transferência realizada com sucesso!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Erro ao realizar transferência!", Toast.LENGTH_SHORT).show();
        }
    }
}
