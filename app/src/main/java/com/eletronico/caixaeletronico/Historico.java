package com.eletronico.caixaeletronico;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class Historico extends AppCompatActivity {

    private RecyclerView recyclerViewHistorico;
    private HistoricoAdapter adapter;
    private Button btVoltar;
    private TextView textSemTransacoes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historico);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        recyclerViewHistorico = findViewById(R.id.recycler_historico);
        btVoltar = findViewById(R.id.bt_voltar_historico);
        textSemTransacoes = findViewById(R.id.text_sem_transacoes);

        recyclerViewHistorico.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HistoricoAdapter(GerenciadorTransacoes.getInstance().getListaTransacoes());
        recyclerViewHistorico.setAdapter(adapter);

        if (GerenciadorTransacoes.getInstance().getListaTransacoes().isEmpty()) {
            textSemTransacoes.setVisibility(View.VISIBLE);
            recyclerViewHistorico.setVisibility(View.GONE);
        } else {
            textSemTransacoes.setVisibility(View.GONE);
            recyclerViewHistorico.setVisibility(View.VISIBLE);
        }

        btVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
