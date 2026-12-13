package GestioneBanca;

import GestioneBanca.TipoOperazione;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimento {

    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final LocalDateTime timestamp;
    private final String nomeCorrentista;
    private final TipoOperazione tipoOperazione;
    private final double importo;
    private final double saldoDopoOperazione;

    public Movimento(String nomeCorrentista, TipoOperazione tipoOperazione, double importo, double saldoDopoOperazione) {
        this.timestamp = LocalDateTime.now();
        this.nomeCorrentista = nomeCorrentista;
        this.tipoOperazione = tipoOperazione;
        this.importo = importo;
        this.saldoDopoOperazione = saldoDopoOperazione;
    }

    public String getNomeCorrentista() {
        return nomeCorrentista;
    }

    public TipoOperazione getTipoOperazione() {
        return tipoOperazione;
    }

    public double getImporto() {
        return importo;
    }

    public double getSaldoDopoOperazione() {
        return saldoDopoOperazione;
    }

    @Override
    public String toString() {
        return String.format(
                "%s | Utente: %s | %s: %.2f | Saldo: %.2f",
                timestamp.format(FORMATO_DATA),
                nomeCorrentista,
                tipoOperazione.name(),
                importo,
                saldoDopoOperazione
        );
    }
}