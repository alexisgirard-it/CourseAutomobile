package partie1;

import java.util.List;

public class Main {
    private final GestionCourses gestion;

    public Main(GestionCourses gestion) {
        this.gestion = gestion;
    }

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("--auto")) {
            Main application = new Main(new GestionCourses());
            application.modeAutomatique();
        } else {
            System.out.println("Pour lancer la course automatique : java -cp build partie1.Main --auto");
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
        System.out.println("Course " + course.getId() + " - " + course.getNom()
                + " (" + course.getDistanceTotale() + " km)");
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
