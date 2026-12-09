package partie1;

import java.util.List;

public class TestsPartie1 {

    private static int nbReussis = 0;

    private static void verifier(boolean condition, String message) {
        if (!condition) {
            System.err.println("ECHEC : " + message);
            System.exit(1);
        }
        nbReussis++;
    }

    private static void verifierException(Runnable action, String message) {
        boolean levee = false;
        try {
            action.run();
        } catch (RuntimeException ex) {
            levee = true;
        }
        if (!levee) {
            System.err.println("ECHEC : " + message);
            System.exit(1);
        }
        nbReussis++;
    }

    private static void testCreationVoiture() {
        GestionCourses gestion = new GestionCourses();
        gestion.ajouterVoiture("V1", "F40", "Ferrari", 25.0);
        Voiture v = gestion.chercherVoiture("V1");

        verifier(v != null, "La voiture V1 doit etre retrouvee");
        verifier("V1".equals(v.getId()), "L'identifiant doit etre V1");
        verifier("F40".equals(v.getNom()), "Le nom doit etre F40");
        verifier("Ferrari".equals(v.getMarque()), "La marque doit etre Ferrari");
        verifier(Math.abs(v.getVitesse() - 25.0) < 1e-6, "La vitesse doit etre 25.0");
    }

    private static void testProgression() {
        Voiture v = new Voiture("V1", "M3", "BMW", 999.0);
        Participation p = new Participation(v);
        p.avancer(100.0, 1);

        verifier(Math.abs(p.getDistanceParcourue() - 999.0) < 1e-6, "Distance attendue 20.0 au tour 1");
        verifier(!p.estArrivee(), "La voiture ne doit pas encore etre arrivee a 20/100");
    }

    private static void testDetectionArrivee() {
        Voiture v = new Voiture("V1", "911", "Porsche", 35.0);
        Participation p = new Participation(v);
        p.avancer(100.0, 1);
        p.avancer(100.0, 2);
        p.avancer(100.0, 3);

        verifier(p.estArrivee(), "La voiture doit etre marquee arrivee a 105/100");
        verifier(p.getTourArrivee() == 3, "Le tour d'arrivee doit etre 3");
        verifier(Math.abs(p.getDistanceParcourue() - 100.0) < 1e-6, "La distance doit etre plafonnee a 100.0");
    }

    private static void testValidationDonnees() {
        verifier(!ValidationEntrees.estValeurPositive(0.0), "0.0 ne doit pas etre valide");
        verifier(!ValidationEntrees.estValeurPositive(-15.0), "Une vitesse negative ne doit pas etre valide");
        verifier(!ValidationEntrees.estTexteRenseigne("   "), "Un texte vide ne doit pas etre valide");

        GestionCourses gestion = new GestionCourses();
        gestion.ajouterVoiture("V1", "Clio", "Renault", 15.0);
        verifierException(() -> gestion.ajouterVoiture("V1", "Megane", "Renault", 18.0),
                "Un identifiant en double doit lever une exception");
    }

    private static void testCoherenceClassement() {
        GestionCourses gestion = new GestionCourses();
        gestion.ajouterVoiture("V1", "Rapide", "Ferrari", 30.0);
        gestion.ajouterVoiture("V2", "Moyenne", "BMW", 15.0);
        gestion.creerCourse("C1", "Grand Prix", 60.0);
        gestion.inscrire("V1");
        gestion.inscrire("V2");

        Course course = gestion.getCourse();
        course.demarrer();
        while (!course.estTerminee()) {
            course.avancerTour();
        }

        List<Participation> classement = course.classement();
        verifier(classement.size() == 2, "Le classement doit contenir 2 participants");
        verifier("V1".equals(classement.get(0).getVoiture().getId()),
                "V1 doit terminer premiere avec 30 km/tour");
    }

    public static void main(String[] args) {
        testCreationVoiture();
        testProgression();
        testDetectionArrivee();
        testValidationDonnees();
        testCoherenceClassement();
        System.out.println("TOUS LES TESTS PARTIE 1 ONT REUSSI (" + nbReussis + " assertions)");
    }
}
