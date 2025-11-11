package com.eletronico.caixaeletronico;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity {

    private EditText editConta;
    private EditText editSenha;
    private Button btEntrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        editConta = findViewById(R.id.edit_conta);
        editSenha = findViewById(R.id.edit_senha);
        btEntrar = findViewById(R.id.bt_entrar);

        btEntrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                realizarLogin();
            }
        });
    }

    private void realizarLogin() {
        String conta = editConta.getText().toString().trim();
        String senha = editSenha.getText().toString().trim();

        if (conta.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean loginSucesso = GerenciadorTransacoes.getInstance().login(conta, senha);

        if (loginSucesso) {
            irParaMenu();
        } else {
            Toast.makeText(this, "Conta ou senha incorreta!", Toast.LENGTH_SHORT).show();
        }
    }

    private void irParaMenu() {
        Intent intent = new Intent(this, Menu.class);
        startActivity(intent);
        finish();
    }
}
