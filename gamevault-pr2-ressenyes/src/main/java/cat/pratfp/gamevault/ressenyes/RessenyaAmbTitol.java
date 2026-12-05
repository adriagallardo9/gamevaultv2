package cat.pratfp.gamevault.ressenyes;

/**
 * Resultat d'una consulta amb JOIN: no és cap taula, és el que volem
 * ensenyar (títol del joc, nota i comentari).
 */
public record RessenyaAmbTitol(String titol, int nota, String comentari) { }
