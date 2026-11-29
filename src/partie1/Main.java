package partie1;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private final GestionCourses gestion;

    public Main(GestionCourses gestion) {
        this.gestion = gestion;
    }

    public static void main(String[] args) {
        Main application = new Main(new GestionCourses());
        if (args.length == 0) {
            application.menu();
        } else if (args.length == 1 && args[0].equals("--auto")) {
            application.modeAutomatique();
        } else {
            System.out.println("Usage : java -cp build partie1.Main [--auto]");
        }
    }

    public void menu() {
        Scanner entree = new Scanner(System.in);
        try {
            while (true) {
                afficherMenu();
                String choix = lireLigne(entree, "Votre choix : ");
                if (choix.equals("0")) {
                    System.out.println("Au revoir !");
                    return;
                }
                try {
                    traiterChoix(choix, entree);
                } catch (IllegalArgumentException e) {
                    System.out.println("Erreur : " + e.getMessage());
                } catch (IllegalStateException e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nFin de la saisie.");
        } finally {
            entree.close();
        }
    }

    private void afficherMenu() {
        System.out.println("\n=== Gestion de courses automobiles ===");
        System.out.println("1. Ajouter une voiture");
        System.out.println("2. Afficher les voitures");
        System.out.println("3. Rechercher une voiture");
        System.out.println("4. Modifier une voiture");
        System.out.println("5. Supprimer une voiture");
        System.out.println("6. Créer et configurer une course");
        System.out.println("7. Démarrer la course");
        System.out.println("8. Consulter les résultats");
        System.out.println("9. Consulter la course courante");
        System.out.println("10. Inscrire des voitures");
        System.out.println("0. Quitter");
    }

    private void traiterChoix(String choix, Scanner entree) {
        switch (choix) {
            case "1":
                ajouterVoiture(entree);
                break;
            case "2":
                afficherVoitures();
                break;
            case "3":
                afficherVoiture(trouverVoiture(lireLigne(entree, "Identifiant : ")));
                break;
            case "4":
                modifierVoiture(entree);
                break;
            case "5":
                gestion.supprimerVoiture(lireLigne(entree, "Identifiant : "));
                System.out.println("Voiture supprimée.");
                break;
            case "6":
                creerCourse(entree);
                break;
            case "7":
                simuler(courseCourante());
                break;
            case "8":
                afficherClassement(courseCourante());
                break;
            case "9":
                afficherCourse(courseCourante());
                break;
            case "10":
                inscrireVoitures(entree);
                break;
            default:
                System.out.println("Choix invalide. Saisis un numéro affiché dans le menu.");
        }
    }

    private String lireLigne(Scanner entree, String invite) {
        System.out.print(invite);
        return entree.nextLine().trim();
    }

    private double lireNombre(Scanner entree, String champ, String unite) {
        String saisie = lireLigne(entree, champ + " (" + unite + ") : ");
        try {
            return Double.parseDouble(saisie.replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(champ + " : saisis un nombre, par exemple 40 ou 40,5.");
        }
    }

    private void ajouterVoiture(Scanner entree) {
        String id = lireLigne(entree, "Identifiant : ");
        String nom = lireLigne(entree, "Nom : ");
        String marque = lireLigne(entree, "Marque : ");
        double vitesse = lireNombre(entree, "Vitesse", "km/tour");
        gestion.ajouterVoiture(id, nom, marque, vitesse);
        System.out.println("Voiture ajoutée.");
    }

    private void afficherVoitures() {
        List<Voiture> voitures = gestion.getVoitures();
        if (voitures.isEmpty()) {
            System.out.println("Aucune voiture enregistrée.");
        }
        for (Voiture voiture : voitures) {
            afficherVoiture(voiture);
        }
    }

    private Voiture trouverVoiture(String id) {
        Voiture voiture = gestion.chercherVoiture(id);
        if (voiture == null) {
            throw new IllegalArgumentException("Aucune voiture trouvée pour l'identifiant " + id + ".");
        }
        return voiture;
    }

    private void afficherVoiture(Voiture voiture) {
        System.out.println(voiture.getId() + " - " + voiture.getNom() + ", "
                + voiture.getMarque() + ", " + voiture.getVitesse() + " km/tour");
    }

    private void modifierVoiture(Scanner entree) {
        String id = lireLigne(entree, "Identifiant : ");
        afficherVoiture(trouverVoiture(id));
        String nom = lireLigne(entree, "Nouveau nom : ");
        String marque = lireLigne(entree, "Nouvelle marque : ");
        double vitesse = lireNombre(entree, "Nouvelle vitesse", "km/tour");
        gestion.modifierVoiture(new Voiture(id, nom, marque, vitesse));
        System.out.println("Voiture modifiée.");
    }

    private Course courseCourante() {
        Course course = gestion.getCourse();
        if (course == null) {
            throw new IllegalStateException("Aucune course configurée. Crée d'abord une course.");
        }
        return course;
    }

    private void creerCourse(Scanner entree) {
        String id = lireLigne(entree, "Identifiant de la course : ");
        String nom = lireLigne(entree, "Nom de la course : ");
        double distance = lireNombre(entree, "Distance", "km");
        gestion.creerCourse(id, nom, distance);
        inscrireVoitures(entree);
    }

    private void inscrireVoitures(Scanner entree) {
        Course course = courseCourante();
        if (course.estTerminee()) {
            throw new IllegalStateException("La course est terminée. Crée une nouvelle course pour inscrire des voitures.");
        }
        System.out.println("Voitures enregistrées :");
        afficherVoitures();
        while (true) {
            String id = lireLigne(entree, "Identifiant à inscrire (Entrée pour terminer) : ");
            if (id.isEmpty()) {
                break;
            }
            try {
                gestion.inscrire(id);
                System.out.println("Voiture " + id + " inscrite.");
            } catch (IllegalArgumentException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
        afficherCourse(course);
    }

    private void afficherCourse(Course course) {
        afficherEnteteCourse(course);
        List<Participation> participations = course.getParticipations();
        System.out.println("Voitures inscrites : " + participations.size());
        for (Participation participation : participations) {
            afficherVoiture(participation.getVoiture());
        }
    }

    public void modeAutomatique() {
        gestion.ajouterVoiture("V01", "Alpine", "Renault", 45);
        gestion.ajouterVoiture("V02", "911", "Porsche", 50);
        gestion.ajouterVoiture("V03", "GT-R", "Nissan", 50);
        gestion.ajouterVoiture("V04", "Clio", "Renault", 30);

        gestion.creerCourse("C01", "Circuit court", 90);
        gestion.inscrire("V04");
        gestion.inscrire("V03");
        gestion.inscrire("V01");
        gestion.inscrire("V02");
        simuler(gestion.getCourse());
    }

    private void simuler(Course course) {
        course.demarrer();
        afficherEnteteCourse(course);
        while (!course.estTerminee()) {
            course.avancerTour();
            System.out.println("Tour " + course.getTour());
            for (Participation participation : course.getParticipations()) {
                System.out.println("  " + participation.getVoiture().getId()
                        + " : " + participation.getDistanceParcourue() + " km");
            }
        }
        afficherClassement(course);
    }

    private void afficherEnteteCourse(Course course) {
        System.out.println("Course " + course.getId() + " - " + course.getNom()
                + " (" + course.getDistanceTotale() + " km)");
    }

    private void afficherClassement(Course course) {
        List<Participation> classement = course.classement();
        Voiture gagnante = classement.get(0).getVoiture();
        System.out.println("Gagnante : " + gagnante.getId() + " - " + gagnante.getNom());
        for (int i = 0; i < classement.size(); i++) {
            Participation participation = classement.get(i);
            Voiture voiture = participation.getVoiture();
            System.out.println((i + 1) + ". " + voiture.getId() + " - " + voiture.getNom() + " : "
                    + participation.getDistanceParcourue() + " km, arrivée au tour "
                    + participation.getTourArrivee());
        }
        System.out.println("Nombre total de tours : " + course.getTour());
    }
}
