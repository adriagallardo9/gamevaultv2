package cat.pratfp.gamevault.ressenyes;

import java.time.LocalDate;

/**
 * Una ressenya: una fila de la taula ressenya convertida en objecte.
 * L'id és null mentre encara no s'ha desat. El comentari pot ser null.
 */
public record Ressenya(Integer id, int jocId, int jugadorId, int nota,
                       String comentari, LocalDate data) {

    public Ressenya {
        // FORAT 1: validació de la nota (1-10) i de la data
        if (nota < 1 || nota > 10) {
            throw new IllegalArgumentException(
                    "La nota ha d'anar de 1 a 10, però és " + nota);
        }
        if (data == null) {
            throw new IllegalArgumentException(
                    "La data de la ressenya no pot ser null");
        }
    }

    /** Una ressenya nova, encara sense id. */
    public static Ressenya nova(int jocId, int jugadorId, int nota,
                                String comentari, LocalDate data) {
        return new Ressenya(null, jocId, jugadorId, nota, comentari, data);
    }

    /** La mateixa ressenya amb l'id que li ha donat la base de dades. */
    public Ressenya ambId(int nouId) {
        return new Ressenya(nouId, jocId, jugadorId, nota, comentari, data);
    }
}
