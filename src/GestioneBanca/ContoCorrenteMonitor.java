package GestioneBanca;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ContoCorrenteMonitor {
    private final String iban;
    private double saldo;
    private final List<String> movimenti;
    private final Path fileStorico;

    ContoCorrenteMonitor(String iban, double saldoIniziale, Path fileStorico){
        this.iban = iban;
        this.saldo = saldoIniziale;
        this.fileStorico = fileStorico;
        this.movimenti = new ArrayList<String>();

    }
    public synchronized void versa(String correntista, double importo){
        if(importo <= 0){
            return;
        }
        saldo += importo;
        registraEScriviUltimoMovimento(correntista, "VERSAMENTO", importo);
    }
    public synchronized boolean preleva(String correntista, double importo){
        if (importo <= 0 || importo > saldo){
            return false;
        }
        saldo -= importo;
        registraEScriviUltimoMovimento(correntista, "PRELIEVO", importo);
        return true;
    }

    public double getSaldo() {
        return saldo;
    }
    public void stampaMovimenti(){

    }
    private void registraEScriviUltimoMovimento(String correntista, String tipo, double importo){
        String riga = String.format(
                "%s | Conto: %s | Utente: %s | %s: %.2f | Saldo: %.2f",
                LocalDateTime.now(),
                iban,
                correntista,
                tipo,
                importo,
                saldo
        );
        //aggiunge la riga (stringa) come nuovo elemente dell'ArrayList
        movimenti.add(riga);
        //prendo l'ultimo movimento della lista e lo scrivo sul file
        String ultimoMovimento = movimenti.get(movimenti.size() - 1);
        appendiSuFile(ultimoMovimento);
    }

    private void appendiSuFile(String riga){
        try {
            if (fileStorico.getParent() != null){
                Files.createDirectories(fileStorico.getParent());
            }
            try (BufferedWriter writer = Files.newBufferedWriter(fileStorico, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND)){
                writer.write(riga);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Errore durante il salvataggio su file (" + fileStorico + "): " + e.getMessage());
        }
    }

}
