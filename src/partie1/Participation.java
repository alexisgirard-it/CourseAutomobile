package partie1;

public class Participation {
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
}
