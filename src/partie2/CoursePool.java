package partie2;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import partie1.Participation;
import partie1.Voiture;

public class CoursePool {
    public static void main(String[] args) {
        double distanceTotale = 90.0;
        long delaiMs = 200;
        int taillePool = 3;

        List<Voiture> voitures = List.of(
                new Voiture("V01", "Alpine", "Renault", 45),
                new Voiture("V02", "911", "Porsche", 50),
                new Voiture("V03", "GT-R", "Nissan", 50),
                new Voiture("V04", "Clio", "Renault", 30)
        );

        ClassementPartage classement = new ClassementPartage();
        ExecutorService pool = Executors.newFixedThreadPool(taillePool);

        System.out.println("=== Départ de la course avec pool de " + taillePool + " threads (" + distanceTotale + " km) ===");
        for (Voiture voiture : voitures) {
            Participation participation = new Participation(voiture);
            VoitureRunnable tache = new VoitureRunnable(participation, distanceTotale, delaiMs, classement);
            pool.submit(tache);
        }

        pool.shutdown();
        try {
            if (!pool.awaitTermination(1, TimeUnit.MINUTES)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
            System.err.println("Attente du pool interrompue : " + e.getMessage());
            return;
        }

        List<Participation> arrivees = classement.getArrivees();
        System.out.println("\n=== Classement final (pool de " + taillePool + " threads) ===");
        for (int i = 0; i < arrivees.size(); i++) {
            Participation p = arrivees.get(i);
            Voiture v = p.getVoiture();
            System.out.println((i + 1) + ". " + v.getId() + " - " + v.getNom()
                    + " (" + p.getDistanceParcourue() + " km, tour " + p.getTourArrivee() + ")");
        }
    }
}