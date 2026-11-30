package partie2;

import partie1.Participation;
import partie1.Voiture;

public class VoitureRunnable implements Runnable {
    private final Participation participation;
    private final double distanceTotale;
    private final long delaiMs;
    private final ClassementPartage classement;

    public VoitureRunnable(Participation participation, double distanceTotale, long delaiMs) {
        this(participation, distanceTotale, delaiMs, null);
    }

    public VoitureRunnable(Participation participation, double distanceTotale, long delaiMs,
                           ClassementPartage classement) {
        if (participation == null) {
            throw new IllegalArgumentException("Une participation est requise.");
        }
        if (!Double.isFinite(distanceTotale) || distanceTotale <= 0) {
            throw new IllegalArgumentException("La distance totale doit être positive.");
        }
        if (delaiMs < 0) {
            throw new IllegalArgumentException("Le délai ne peut pas être négatif.");
        }
        this.participation = participation;
        this.distanceTotale = distanceTotale;
        this.delaiMs = delaiMs;
        this.classement = classement;
    }

    @Override
    public void run() {
        Voiture voiture = participation.getVoiture();
        int tour = 1;

        while (!participation.estArrivee()) {
            participation.avancer(distanceTotale, tour);
            System.out.println("[" + voiture.getId() + " - " + voiture.getNom() + "] Tour "
                    + tour + " -> " + participation.getDistanceParcourue() + " / "
                    + distanceTotale + " km");

            if (participation.estArrivee() && classement != null) {
                classement.enregistrerArrivee(participation);
            }

            tour++;

            if (!participation.estArrivee() && delaiMs > 0) {
                try {
                    Thread.sleep(delaiMs);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }
}