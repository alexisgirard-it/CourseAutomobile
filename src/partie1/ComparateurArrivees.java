package partie1;

import java.util.Comparator;

class ComparateurArrivees implements Comparator<Participation> {
    @Override
    public int compare(Participation premiere, Participation seconde) {
        int parTour = Integer.compare(premiere.getTourArrivee(), seconde.getTourArrivee());
        if (parTour != 0) {
            return parTour;
        }

        Voiture voiture1 = premiere.getVoiture();
        Voiture voiture2 = seconde.getVoiture();
        if (voiture1.getVitesse() > voiture2.getVitesse()) {
            return -1;
        }
        if (voiture1.getVitesse() < voiture2.getVitesse()) {
            return 1;
        }

        return voiture1.getId().compareTo(voiture2.getId());
    }
}
