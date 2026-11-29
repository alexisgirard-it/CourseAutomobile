package partie1;

public class Participation {
    private static final double MARGE_ARRONDI_PAR_TOUR = 2.5e-16;

    private final Voiture voiture;
    private double distanceParcourue;
    private int tourArrivee;

    public Participation(Voiture voiture) {
        if (voiture == null) {
            throw new IllegalArgumentException("Une participation doit être associée à une voiture.");
        }
        this.voiture = voiture;
    }

    public Voiture getVoiture() {
        return voiture;
    }

    public double getDistanceParcourue() {
        return distanceParcourue;
    }

    public int getTourArrivee() {
        return tourArrivee;
    }

    public boolean estArrivee() {
        return tourArrivee > 0;
    }

    public void avancer(double distanceTotale, int tour) {
        if (estArrivee()) {
            return;
        }
        if (tour < 1 || !Double.isFinite(distanceTotale) || distanceTotale <= 0) {
            throw new IllegalArgumentException("Le tour et la distance de la course doivent être positifs.");
        }

        double vitesse = voiture.getVitesse();
        double distanceAuTour = tour * vitesse;
        double tempsTheorique = distanceTotale / vitesse;
        double margeArrondi = tour * MARGE_ARRONDI_PAR_TOUR;
        if (distanceAuTour >= distanceTotale || (tour > 1 && tempsTheorique - tour <= margeArrondi)) {
            distanceParcourue = distanceTotale;
            tourArrivee = tour;
        } else {
            distanceParcourue = distanceAuTour;
        }
    }
}
