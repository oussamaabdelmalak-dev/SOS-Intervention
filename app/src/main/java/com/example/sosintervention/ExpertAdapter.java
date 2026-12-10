package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    // Constructeur mta3 ExpertAdapter eli ywarreth obligatoirement men ArrayAdapter<Expert>
    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // Nchoufou ken el view mawjouda (recyclage) walla na3mlou inflate lel layout item_expert.xml
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_expert, parent, false);
        }

        // Nekhdhou l'expert mta3 el position hedhi
        Expert expert = getItem(position);

        // Narbtou les composants graphiques mta3 el ligne
        ImageView imgIcone = convertView.findViewById(R.id.imgIcone);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        View viewPastille = convertView.findViewById(R.id.viewPastille);

        if (expert != null) {
            // N3abbiw les infos mta3 l'expert fel vues
            imgIcone.setImageResource(expert.getIconeResId());
            tvNom.setText(expert.getNom());
            tvSpecialite.setText(expert.getSpecialite());
            tvTarif.setText(Config.formatTarif(expert.getTarifHoraire()));

            // Pastille khadhra ken disponible w 7amra ken indisponible
            if (expert.isEstDisponible()) {
                viewPastille.setBackgroundResource(R.drawable.pastille_verte);
            } else {
                viewPastille.setBackgroundResource(R.drawable.pastille_rouge);
            }

            // Regle d'affichage conditionnel: indisponible W tarif strictement akber men 50 DT
            if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50.0) {
                // Fond mta3 el ligne ywalli gris clair
                convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
                // Tarif ywalli bel a7mar w machattab (barre)
                tvTarif.setTextColor(Color.RED);
                tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            } else {
                // Narj3ou el style par defaut bech ma ysirch bug ki el ListView t3awed testa3mel el vues
                convertView.setBackgroundColor(Color.TRANSPARENT);
                tvTarif.setTextColor(Color.parseColor("#212121"));
                tvTarif.setPaintFlags(tvTarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            }
        }

        return convertView;
    }
}
