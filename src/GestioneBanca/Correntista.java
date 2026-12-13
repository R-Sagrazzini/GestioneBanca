package GestioneBanca;

import GestioneBanca.ContoCorrenteMonitor;

import java.util.Random;

public class Correntista extends Thread {

    private String nome;
    private ContoCorrenteMonitor conto;   // riferimento al conto condiviso gestito tramite classe monitor
    private int numeroOperazioni;         // quante operazioni deve provare a fare questo thread
    private double importoMassimo;
    private Random random;                // generatore di numeri casuali per scelte e importi

    public Correntista(String nome, ContoCorrenteMonitor conto, int numeroOperazioni, double importoMassimo) {
        // passa il nome alla superclasse Thread per dare un nome leggibile al thread di sistema
        super(nome);
        this.nome = nome;
        this.conto = conto;
        this.numeroOperazioni = numeroOperazioni;
        this.importoMassimo = importoMassimo;
        // crea un'istanza di Random per generare valori casuali durante l'esecuzione
        this.random = new Random();
    }

    @Override
    public void run() {
        // ripete il ciclo per il numero di operazioni stabilito per questo correntista
        for (int i = 0; i < numeroOperazioni; i++) {

            //sceglie a caso tra versamento (true) e prelievo (false)
            boolean faVersamento = random.nextBoolean();

            // genera un importo casuale compreso tra 1.0 e importoMassimo
            // nextDouble restituisce un numero tra 0.0 e 1.0, lo moltiplico per l'importo massimo e sommo 1 per partire in ogni caso da 1.0
            double importo = 1 + (random.nextDouble() * (importoMassimo - 1));
            //arrotonda l'importo a 2 cifre decimali (es. 23.45)
            importo = Math.round(importo * 100.0) / 100.0;

            // esegue l'operazione scelta sul conto condiviso (i metodi del monitor sono synchronized)
            if (faVersamento) {
                // chiama versa()
                conto.versa(nome, importo);
                System.out.println(nome + " ha versato " + importo + " €" );
            } else {
                // chiama preleva(): restituisce true se il saldo bastava, false se era insufficiente
                boolean riuscito = conto.preleva(nome, importo);
                if (riuscito) {
                    System.out.println(nome + " ha prelevato " + importo + " €");
                } else {
                    System.out.println(nome + " non ha potuto prelevare " + importo + " € (saldo insufficiente)");
                }
            }

            // aspetta un tempo casuale (tra 50 e 199 ms) prima della prossima operazione
            try {
                Thread.sleep(50 + random.nextInt(150));
            } catch (InterruptedException e) {
                // se il thread viene interrotto mentre dorme, ripristina il flag di interruzione
                // ed esce dal ciclo in modo pulito
                Thread.currentThread().interrupt();
                break;
            }
        }
        // quando il ciclo for finisce, run() termina e il thread conclude il suo lavoro
    }
}