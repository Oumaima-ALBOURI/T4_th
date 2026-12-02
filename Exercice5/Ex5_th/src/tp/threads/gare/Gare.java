
package tp.threads.gare;

public class Gare {

    private boolean trainPresent = false;
    private int capacite = 0;

    // Les passagers attendent le train
    public synchronized void attendreTrain(String nomPassager)
            throws InterruptedException {

        System.out.println(nomPassager + " : j'attends le train.");

        while (!trainPresent || capacite <= 0) {
            wait();
        }

        capacite--;

        System.out.println(nomPassager
                + " : j'embarque (places restantes = "
                + capacite + ").");
    }

    // Arrivée du train
    public synchronized void arriveeTrain(int places) {

        trainPresent = true;
        capacite = places;

        System.out.println("Le train arrive avec " + places + " places.");

        notifyAll();
    }

    // Départ du train
    public synchronized void departTrain() {

        trainPresent = false;

        System.out.println("Le train est reparti.");
    }
}
