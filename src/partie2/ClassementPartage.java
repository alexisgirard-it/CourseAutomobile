package partie2;

import java.util.ArrayList;
import java.util.List;
import partie1.Participation;

public class ClassementPartage {
    private final List<Participation> arrivees = new ArrayList<>();
    private final Object verrou = new Object();

    public void enregistrerArrivee(Participation participation) {
        if (participation == null) {
            throw new IllegalArgumentException("La participation ne peut pas être nulle.");
        }
        synchronized (verrou) {
            if (!arrivees.contains(participation)) {
                arrivees.add(participation);
            }
        }
    }

    public List<Participation> getArrivees() {
        synchronized (verrou) {
            return new ArrayList<>(arrivees);
        }
    }
}