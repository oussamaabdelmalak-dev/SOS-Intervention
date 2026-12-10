package com.example.sosintervention;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Flèche retour fel ActionBar bech nrajjou lel liste
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Nrecupiriw l'Intent eli je mel MainActivity bel cles OA_*
        Intent intent = getIntent();
        String nom = intent.getStringExtra(Config.KEY_NOM);
        String specialite = intent.getStringExtra(Config.KEY_SPECIALITE);
        double tarif = intent.getDoubleExtra(Config.KEY_TARIF, 0.0);
        String telephone = intent.getStringExtra(Config.KEY_TELEPHONE);
        String email = intent.getStringExtra(Config.KEY_EMAIL);
        double latitude = intent.getDoubleExtra(Config.KEY_LATITUDE, 0.0);
        double longitude = intent.getDoubleExtra(Config.KEY_LONGITUDE, 0.0);
        boolean estDisponible = intent.getBooleanExtra(Config.KEY_DISPO, false);
        int iconeResId = intent.getIntExtra(Config.KEY_ICONE, R.drawable.ic_expert_tool);
        int position = intent.getIntExtra(Config.KEY_POSITION, 1);
        int total = intent.getIntExtra(Config.KEY_TOTAL, 12);

        // Narbtou les vues mta3 activity_detail.xml
        TextView tvRang = findViewById(R.id.tvDetailRang);
        ImageView imgIcone = findViewById(R.id.imgDetailIcone);
        TextView tvNom = findViewById(R.id.tvDetailNom);
        TextView tvSpecialite = findViewById(R.id.tvDetailSpecialite);
        TextView tvTarif = findViewById(R.id.tvDetailTarif);
        TextView tvDispo = findViewById(R.id.tvDetailDispo);
        TextView tvContact = findViewById(R.id.tvDetailContact);

        // N3abbiw el profil complet mta3 l'expert wel rang mta3ou
        tvRang.setText("Intervenant n° " + position + " sur " + total);
        imgIcone.setImageResource(iconeResId);
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvTarif.setText("Tarif horaire : " + Config.formatTarif(tarif));

        if (estDisponible) {
            tvDispo.setText("Statut : Disponible");
            tvDispo.setTextColor(Color.parseColor("#2E7D32"));
        } else {
            tvDispo.setText("Statut : Indisponible");
            tvDispo.setTextColor(Color.parseColor("#C62828"));
        }

        tvContact.setText("Tél : " + telephone + "\nEmail : " + email + "\nGPS : " + latitude + ", " + longitude);
    }

    // Retour lel liste ki nclikiw 3la el fleche
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
