# SOS-Intervention

Application Android (Java / XML) de mise en relation rapide avec des experts et techniciens d'intervention d'urgence en Tunisie.

## Membres du groupe
* **Oussema Abdelmalak** (Branche `oussema`)
* **Ayoub Krifi** (Branche `ayoub`)

## Fonctionnalités principales
* **Liste personnalisée (`ListView` + `ExpertAdapter`)** : Affichage des intervenants avec icône de spécialité, nom, spécialité, tarif horaire en DT et pastille de disponibilité (verte/rouge).
* **Filtrage dynamique** : `Switch` permettant d'afficher uniquement les experts disponibles en temps réel.
* **Style conditionnel** : Mise en forme spécifique (fond grisé et tarif barré en rouge) pour les experts indisponibles dont le tarif dépasse 50 DT.
* **Fiche détaillée (`DetailActivity`)** : Transmission complète des données via `Intent` explicite avec affichage du rang (`Intervenant n° X sur Y`) et navigation retour dans l'`ActionBar`.
* **Intents implicites sécurisés (`resolveActivity`)** :
  * **Appeler** (`ACTION_DIAL` avec `tel:`)
  * **Localiser** (`ACTION_VIEW` avec `geo:`)
  * **Demander un devis** (`ACTION_SENDTO` avec `mailto:` pré-rempli et signé)
  * Gestion d'absence d'application cible par un message `Toast` explicite.

## Organisation Git
* `main` : Configuration Gradle, Manifest, ressources de base et version finale fusionnée.
* `oussema` : Constantes (`Config`), modèle (`Expert`), layouts principaux, `ExpertAdapter` et `MainActivity`.
* `ayoub` : Icônes vectorielles des spécialités, `activity_detail.xml`, `DetailActivity` et documentation (`README.md`).
