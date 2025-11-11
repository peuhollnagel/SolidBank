package com.eletronico.caixaeletronico;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class HistoricoAdapter extends RecyclerView.Adapter<HistoricoAdapter.ViewHolder> {

    private ArrayList<Transacao> listaTransacoes;

    public HistoricoAdapter(ArrayList<Transacao> listaTransacoes) {
        this.listaTransacoes = listaTransacoes;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_transacao, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Transacao transacao = listaTransacoes.get(position);

        holder.textTipo.setText(transacao.getDescricao());
        holder.textData.setText(transacao.getData());

        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        holder.textValor.setText(formatoMoeda.format(transacao.getValor()));
    }

    @Override
    public int getItemCount() {
        return listaTransacoes.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textTipo;
        TextView textValor;
        TextView textData;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textTipo = itemView.findViewById(R.id.text_tipo);
            textValor = itemView.findViewById(R.id.text_valor);
            textData = itemView.findViewById(R.id.text_data);
        }
    }
}
