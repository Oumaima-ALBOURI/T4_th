
package tp.threads.compte;

public class Compte {

    private int solde = 0;

    public void ajouter(int s) {
        solde += s;
        System.out.print(" ajoute " + s);
    }

    public void retirer(int s) {
        solde -= s;
        System.out.print(" retire " + s);
    }

    public void operationNulle(int s) {
        solde += s;
        System.out.print(" ajoute " + s);
        solde -= s;
        System.out.print(" retire " + s);
    }

    public int getSolde() {
        return solde;
    }
}
