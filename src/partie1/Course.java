package partie1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Course {
    private final String id;
    private final String nom;
    private final double distanceTotale;
    private final List<Participation> participations = new ArrayList<>();
    private int tour;
    private boolean departDonne;

    public Course(String id, String nom, double distance) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant de la course doit être renseigné.");
        }
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de la course doit être renseigné.");
        }
        if (!Double.isFinite(distance) || distance <= 0) {
            throw new IllegalArgumentException("La distance doit être un nombre fini supérieur à zéro.");
        }

        this.id = id.trim();
        this.nom = nom.trim();
        this.distanceTotale = distance;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getDistanceTotale() {
        return distanceTotale;
    }

    public int getTour() {
        return tour;
    }

    public List<Participation> getParticipations() {
        return new ArrayList<>(participations);
    }

    public void inscrire(Voiture voiture) {
        if (departDonne) {
            throw new IllegalStateException("Les inscriptions sont closes, le départ a déjà été donné.");
        }
        if (voiture == null) {
            throw new IllegalArgumentException("Choisis une voiture à inscrire.");
        }
        if (contient(voiture.getId())) {
            throw new IllegalArgumentException("La voiture " + voiture.getId() + " est déjà inscrite.");
        }

        participations.add(new Participation(voiture));
    }

    public boolean contient(String id) {
        if (id == null) {
            return false;
        }

        String identifiant = id.trim();
        for (Participation participation : participations) {
            if (participation.getVoiture().getId().equals(identifiant)) {
                return true;
            }
        }
        return false;
    }

    public void demarrer() {
        if (departDonne) {
            throw new IllegalStateException("Le départ a déjà été donné.");
        }
        if (participations.size() < 2) {
            throw new IllegalStateException("Il faut au moins deux voitures inscrites pour démarrer la course.");
        }
        for (Participation participation : participations) {
            if (distanceTotale / participation.getVoiture().getVitesse() > Integer.MAX_VALUE) {
                throw new IllegalStateException("La course demande trop de tours pour la vitesse de la voiture "
                        + participation.getVoiture().getId() + ".");
            }
        }
        departDonne = true;
    }

    public void avancerTour() {
        if (!departDonne) {
            throw new IllegalStateException("Donne le départ avant de faire avancer la course.");
        }
        if (estTerminee()) {
            return;
        }
        tour++;
        for (Participation participation : participations) {
            if (!participation.estArrivee()) {
                participation.avancer(distanceTotale, tour);
            }
        }
    }

    public boolean estTerminee() {
        if (!departDonne) {
            return false;
        }
        for (Participation participation : participations) {
            if (!participation.estArrivee()) {
                return false;
            }
        }
        return true;
    }

    public List<Participation> classement() {
        if (!estTerminee()) {
            throw new IllegalStateException("Le classement sera disponible à la fin de la course.");
        }
        List<Participation> resultats = getParticipations();
        Collections.sort(resultats, new ComparateurArrivees());
        return resultats;
    }
}
