package partie1;

public final class ValidationEntrees {

    private ValidationEntrees() {
    }

    public static boolean estValeurPositive(double valeur) {
        return valeur > 0;
    }

    public static boolean estTexteRenseigne(String texte) {
        return texte != null && !texte.trim().isEmpty();
    }
}