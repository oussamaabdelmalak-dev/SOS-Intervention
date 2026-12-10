package com.example.sosintervention;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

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

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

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

        // 1. Bouton Appeler : Intent implicite ACTION_DIAL
        btnAppeler.setOnClickListener(v ->
                lancerSecurise(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone)),
                        "Aucune application d'appel disponible sur cet appareil."));

        // 2. Bouton Localiser : Intent implicite ACTION_VIEW 3la GPS (Locale.US bech el fasla tkoun point)
        btnLocaliser.setOnClickListener(v -> {
            Uri geoUri = Uri.parse(String.format(Locale.US, "geo:%f,%f?q=%f,%f(%s)",
                    latitude, longitude, latitude, longitude, Uri.encode(nom)));
            lancerSecurise(new Intent(Intent.ACTION_VIEW, geoUri),
                    "Aucune application de cartographie disponible sur cet appareil.");
        });

        // 3. Bouton Demander un devis : ACTION_SENDTO (mailto: bark bech yodhhar ken app el email)
        btnDevis.setOnClickListener(v -> {
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            emailIntent.setData(Uri.parse("mailto:" + email));
            emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
            // El message youfa lezem bel signature (esm w la9ab kemlin)
            emailIntent.putExtra(Intent.EXTRA_TEXT,
                    "Bonjour " + nom + ",\n\n"
                    + "Je souhaite demander un devis pour une intervention en tant que " + specialite + ".\n\n"
                    + "Cordialement,\n" + Config.SIGNATURE);
            lancerSecurise(emailIntent, "Aucune application de messagerie disponible sur cet appareil.");
        });
    }

    // Retour lel liste ki nclikiw 3la el fleche
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    // Methode wa7da lel 3 intents: nthabtou b resolveActivity() 9bal startActivity() sinon Toast
    private void lancerSecurise(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}
