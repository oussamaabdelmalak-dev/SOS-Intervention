package com.example.sosintervention;

public class Expert {
    // 3arrafna les attributs mta3 l'expert (ouvrier/intervenant)
    private String nom;
    private String specialite;
    private double tarifHoraire;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId;

    // Constructeur bech na3mlou initialisation lel expert bel donnees mta3ou el kol
    public Expert(String nom, String specialite, double tarifHoraire, String telephone,
                  String email, double latitude, double longitude, boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // Les Getters bech nekhdhou kol attribut wa7dou
    public String getNom() {
        return nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public double getTarifHoraire() {
        return tarifHoraire;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public boolean isEstDisponible() {
        return estDisponible;
    }

    public int getIconeResId() {
        return iconeResId;
    }
}
