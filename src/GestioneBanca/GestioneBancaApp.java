package GestioneBanca;

import GestioneBanca.ContoCorrenteMonitor;
import GestioneBanca.Correntista;

import java.nio.file.Path;

public class GestioneBancaApp {

    public static void main(String[] args) {
        // 1. Crea i due conti correnti condivisi, ciascuno con il proprio file di storico
        ContoCorrenteMonitor conto1 = new ContoCorrenteMonitor(
                "IT60X0542811101000000123456",
                500.00,
                Path.of("storico_conto1.txt")
        );

        ContoCorrenteMonitor conto2 = new ContoCorrenteMonitor(
                "IT60X0542811101000000654321",
                300.00,
                Path.of("storico_conto2.txt")
        );

        // 2. Crea 3 correntisti per il primo conto e 2 per il secondo
        Correntista c1 = new Correntista("Alice", conto1, 2, 120.0);
        Correntista c2 = new Correntista("Bob", conto1, 2, 120.0);
        Correntista c3 = new Correntista("Carla", conto1, 2, 120.0);

        Correntista c4 = new Correntista("Davide", conto2, 2, 100.0);
        Correntista c5 = new Correntista("Elena", conto2, 2, 100.0);

        // 3. Avvia tutti i thread in parallelo
        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();

        // 4. Attende che tutti i correntisti terminino le loro operazioni
        try {
            c1.join();
            c2.join();
            c3.join();
            c4.join();
            c5.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Attesa dei thread interrotta: " + e.getMessage());
        }

        // 5. Controllo finale: saldi aggiornati e storici salvati
        System.out.println("\n--- RISULTATI FINALI ---");
        System.out.printf("Saldo finale Conto 1: %.2f €%n", conto1.getSaldo());
        System.out.printf("Saldo finale Conto 2: %.2f €%n%n", conto2.getSaldo());

        conto1.stampaMovimenti();
        System.out.println();
        conto2.stampaMovimenti();
    }
}