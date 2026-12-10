package com.example.sosintervention;

// Fichier mta3 les constantes: kol chay yetbaddel men blasa wa7da (idea men projet 2)
public class Config {
    // Initiales mta3i (Oussema Abdelmalak) bel 7orouf el kbar
    public static final String PREFIX = "OA_";
    // El signature lezem tkoun el esm w el la9ab el kemlin
    public static final String SIGNATURE = "Oussema Abdelmalak";

    // Les cles mta3 putExtra kolhom yebdew bel PREFIX
    public static final String KEY_NOM = PREFIX + "EXPERT_NOM";
    public static final String KEY_SPECIALITE = PREFIX + "EXPERT_SPECIALITE";
    public static final String KEY_TARIF = PREFIX + "EXPERT_TARIF";
    public static final String KEY_TELEPHONE = PREFIX + "EXPERT_TELEPHONE";
    public static final String KEY_EMAIL = PREFIX + "EXPERT_EMAIL";
    public static final String KEY_LATITUDE = PREFIX + "EXPERT_LATITUDE";
    public static final String KEY_LONGITUDE = PREFIX + "EXPERT_LONGITUDE";
    public static final String KEY_DISPO = PREFIX + "EXPERT_DISPO";
    public static final String KEY_ICONE = PREFIX + "EXPERT_ICONE";
    public static final String KEY_POSITION = PREFIX + "EXPERT_POSITION";
    public static final String KEY_TOTAL = PREFIX + "EXPERT_TOTAL";

    // Tarif: nokhrjou ra9am sa7i7 ken ma fihch fasla (45 DT/h), sinon ma3a el fasla (45.5 DT/h)
    public static String formatTarif(double tarif) {
        if (tarif == Math.rint(tarif)) {
            return ((int) tarif) + " DT/h";
        }
        return tarif + " DT/h";
    }
}
