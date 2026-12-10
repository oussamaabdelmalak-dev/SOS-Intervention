package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Expert> tousLesExperts;
    private ArrayList<Expert> expertsAffiches;
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Nrecupiriw el Switch w el ListView mel layout
        Switch switchDisponibles = findViewById(R.id.switchDisponibles);
        ListView listViewExperts = findViewById(R.id.listViewExperts);

        // Ncharjiw 12 experts fel memoire au lancement
        tousLesExperts = new ArrayList<>();
        chargerExperts();

        // Liste li bech tetafficha fel ListView
        expertsAffiches = new ArrayList<>(tousLesExperts);

        // Na3mlou instance wa7da bark mta3 ExpertAdapter
        adapter = new ExpertAdapter(this, expertsAffiches);
        listViewExperts.setAdapter(adapter);

        // Filtre dynamique: nbadlou el liste w na3mlou notifyDataSetChanged() bla ma na3mlou new ExpertAdapter
        switchDisponibles.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                expertsAffiches.clear();
                if (isChecked) {
                    // Nzidou ken les experts li disponibles
                    for (Expert expert : tousLesExperts) {
                        if (expert.isEstDisponible()) {
                            expertsAffiches.add(expert);
                        }
                    }
                } else {
                    // Nraj3ou les experts el kol
                    expertsAffiches.addAll(tousLesExperts);
                }
                // Rafraichissement mta3 l'adapter existant bla re-instanciation
                adapter.notifyDataSetChanged();
            }
        });

        // Navigation lel DetailActivity b Intent explicite ki nclikiw 3la ligne
        listViewExperts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Expert expertChoisi = expertsAffiches.get(position);

                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                // Nba3thou les infos el kol mta3 l'expert w rang mta3ou fel liste
                intent.putExtra(Config.KEY_NOM, expertChoisi.getNom());
                intent.putExtra(Config.KEY_SPECIALITE, expertChoisi.getSpecialite());
                intent.putExtra(Config.KEY_TARIF, expertChoisi.getTarifHoraire());
                intent.putExtra(Config.KEY_TELEPHONE, expertChoisi.getTelephone());
                intent.putExtra(Config.KEY_EMAIL, expertChoisi.getEmail());
                intent.putExtra(Config.KEY_LATITUDE, expertChoisi.getLatitude());
                intent.putExtra(Config.KEY_LONGITUDE, expertChoisi.getLongitude());
                intent.putExtra(Config.KEY_DISPO, expertChoisi.isEstDisponible());
                intent.putExtra(Config.KEY_ICONE, expertChoisi.getIconeResId());
                intent.putExtra(Config.KEY_POSITION, position + 1); // +1 bech el rang yabda men 1
                intent.putExtra(Config.KEY_TOTAL, expertsAffiches.size());

                startActivity(intent);
            }
        });
    }

    // Methode t3abbi ArrayList b 13 experts varies (disponibles w indisponibles)
    private void chargerExperts() {
        tousLesExperts.add(new Expert("Sami Ben Ali", "Plombier", 45.0, "+21622111222", "sami.plombier@gmail.com", 36.8065, 10.1815, true, R.drawable.ic_expert_water));
        tousLesExperts.add(new Expert("Karim Trabelsi", "Serrurier", 60.0, "+21655222333", "karim.serrurier@gmail.com", 36.8190, 10.1658, false, R.drawable.ic_expert_lock));
        tousLesExperts.add(new Expert("Nadia Gharbi", "Réparateur Machine à Café", 55.0, "+21698333444", "nadia.cafe@gmail.com", 36.8500, 10.1900, true, R.drawable.ic_expert_coffee));
        tousLesExperts.add(new Expert("Walid Mansouri", "Électricien", 70.0, "+21621444555", "walid.elec@gmail.com", 36.7980, 10.1710, false, R.drawable.ic_expert_bolt));
        tousLesExperts.add(new Expert("Amine Jaziri", "Réparateur Telecom", 40.0, "+21650555666", "amine.telecom@gmail.com", 36.8300, 10.2200, true, R.drawable.ic_expert_telecom));
        tousLesExperts.add(new Expert("Youssef Khelifi", "Climatisation", 80.0, "+21629666777", "youssef.clim@gmail.com", 36.8665, 10.1647, false, R.drawable.ic_expert_tool));
        tousLesExperts.add(new Expert("Hela Bouazizi", "Vitrier", 35.0, "+21692777888", "hela.vitrier@gmail.com", 36.8100, 10.1500, true, R.drawable.ic_expert_wrench));
        tousLesExperts.add(new Expert("Mehdi Ayari", "Menuisier", 50.0, "+21654888999", "mehdi.menuisier@gmail.com", 36.8400, 10.1800, false, R.drawable.ic_expert_tool));
        tousLesExperts.add(new Expert("Ines Dridi", "Chauffagiste", 65.0, "+21623999000", "ines.chauffage@gmail.com", 36.7800, 10.2000, true, R.drawable.ic_expert_bolt));
        tousLesExperts.add(new Expert("Tarek Hammami", "Réparateur Électroménager", 55.0, "+21697123456", "tarek.electro@gmail.com", 36.8250, 10.1950, false, R.drawable.ic_expert_build));
        tousLesExperts.add(new Expert("Bilel Saidi", "Peintre", 30.0, "+21652654321", "bilel.peintre@gmail.com", 36.8120, 10.1750, true, R.drawable.ic_expert_tool));
        tousLesExperts.add(new Expert("Rim Mansouri", "Réparateur Machine à Café", 45.5, "+21622555555", "rim.cafe@gmail.com", 36.8625, 10.1956, false, R.drawable.ic_expert_coffee));
        tousLesExperts.add(new Expert("Rami Oueslati", "Technicien Alarme", 90.0, "+21628789012", "rami.alarme@gmail.com", 36.8550, 10.2100, false, R.drawable.ic_expert_lock));
    }
}
