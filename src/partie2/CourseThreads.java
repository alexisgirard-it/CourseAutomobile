package partie2;

import java.util.ArrayList;
import java.util.List;
import partie1.Participation;
import partie1.Voiture;

public class CourseThreads {
    public static void main(String[] args) {
        double distanceTotale = 90.0;
        long delaiMs = 200;

        List<Voiture> voitures = List.of(
                new Voiture("V01", "Alpine", "Renault", 45),
                new Voiture("V02", "911", "Porsche", 50),
                new Voiture("V03", "GT-R", "Nissan", 50),
                new Voiture("V04", "Clio", "Renault", 30)
        );

        ClassementPartage classement = new ClassementPartage();
        List<Thread> threads = new ArrayList<>();

        for (Voiture voiture : voitures) {
            Participation participation = new Participation(voiture);
            VoitureRunnable tache = new VoitureRunnable(participation, distanceTotale, delaiMs, classement);
            Thread thread = new Thread(tache, "Thread-" + voiture.getId());
            threads.add(thread);
        }

        System.out.println("=== Départ de la course concurrente (" + distanceTotale + " km) ===");
        for (Thread thread : threads) {
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Attente interrompue : " + e.getMessage());
                return;
            }
        }

        List<Participation> arrivees = classement.getArrivees();
        System.out.println("\n=== Classement final (ordre d'arrivée) ===");
        for (int i = 0; i < arrivees.size(); i++) {
            Participation p = arrivees.get(i);
            Voiture v = p.getVoiture();
            System.out.println((i + 1) + ". " + v.getId() + " - " + v.getNom()
                    + " (" + p.getDistanceParcourue() + " km, tour " + p.getTourArrivee() + ")");
        }
    }
}