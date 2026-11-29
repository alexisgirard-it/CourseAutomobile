package partie1;

import java.util.ArrayList;
import java.util.List;

public class GestionCourses {
    private final List<Voiture> voitures = new ArrayList<>();
    private Course courseCourante;

    public GestionCourses() {
    }

    public void ajouterVoiture(String id, String nom, String marque, double vitesse) {
        if (chercherVoiture(id) != null) {
            throw new IllegalArgumentException("Identifiant déjà utilisé : " + id.trim() + ".");
        }
        voitures.add(new Voiture(id, nom, marque, vitesse));
    }

    public Voiture chercherVoiture(String id) {
        int index = indexVoiture(id);
        if (index == -1) {
            return null;
        }
        return voitures.get(index);
    }

    public List<Voiture> getVoitures() {
        return new ArrayList<>(voitures);
    }

    public void modifierVoiture(Voiture nouvelleFiche) {
        if (nouvelleFiche == null) {
            throw new IllegalArgumentException("Renseigne la nouvelle fiche de la voiture.");
        }
        int index = indexVoitureModifiable(nouvelleFiche.getId());
        voitures.set(index, nouvelleFiche);
    }

    public void supprimerVoiture(String id) {
        voitures.remove(indexVoitureModifiable(id));
    }

    public void creerCourse(String id, String nom, double distance) {
        courseCourante = new Course(id, nom, distance);
    }

    public Course getCourse() {
        return courseCourante;
    }

    public void inscrire(String id) {
        if (courseCourante == null) {
            throw new IllegalStateException("Crée une course avant d'inscrire une voiture.");
        }
        Voiture voiture = chercherVoiture(id);
        if (voiture == null) {
            throw new IllegalArgumentException("Aucune voiture trouvée pour l'identifiant " + id + ".");
        }
        courseCourante.inscrire(voiture);
    }

    private int indexVoiture(String id) {
        if (id == null) {
            return -1;
        }
        String identifiant = id.trim();
        for (int i = 0; i < voitures.size(); i++) {
            if (voitures.get(i).getId().equals(identifiant)) {
                return i;
            }
        }
        return -1;
    }

    private int indexVoitureModifiable(String id) {
        int index = indexVoiture(id);
        if (index == -1) {
            throw new IllegalArgumentException("Aucune voiture trouvée pour l'identifiant " + id + ".");
        }
        if (courseCourante != null && !courseCourante.estTerminee() && courseCourante.contient(id)) {
            throw new IllegalStateException("La voiture " + id.trim() + " est inscrite à une course non terminée.");
        }
        return index;
    }
}
