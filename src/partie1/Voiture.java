package partie1;

public final class Voiture {
    private final String id;
    private final String nom;
    private final String marque;
    private final double vitesse;

    public Voiture(String id, String nom, String marque, double vitesse) {
        this.id = verifierTexte(id, "L'identifiant de la voiture");
        this.nom = verifierTexte(nom, "Le nom de la voiture");
        this.marque = verifierTexte(marque, "La marque de la voiture");
        if (!Double.isFinite(vitesse) || vitesse <= 0) {
            throw new IllegalArgumentException("La vitesse doit être un nombre fini supérieur à zéro.");
        }
        this.vitesse = vitesse;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getMarque() {
        return marque;
    }

    public double getVitesse() {
        return vitesse;
    }

    private static String verifierTexte(String valeur, String champ) {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new IllegalArgumentException(champ + " doit être renseigné.");
        }
        return valeur.trim();
    }
}
