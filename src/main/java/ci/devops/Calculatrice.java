package ci.devops;

/**
 * Calculatrice simple utilisee pour demontrer l'integration continue avec Jenkins.
 */
public class Calculatrice {

    public int additionner(int a, int b) {
        return a + b;
    }

    public int soustraire(int a, int b) {
        return a - b;
    }

    public int multiplier(int a, int b) {
        int resultat = a * b;
        return resultat;
    }

    public int diviser(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zero impossible");
        }
        return a / b;
    }
}
