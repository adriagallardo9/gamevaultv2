package cat.pratfp.gamevault.ressenyes;

import java.util.List;
import java.util.OptionalDouble;

/** QUÈ es pot fer amb les ressenyes. Ja està fet: no el canviïs. */
public interface RessenyaDao {

    /** Les ressenyes d'un joc, de la més antiga a la més nova. */
    List<Ressenya> perJoc(int jocId);

    /** La nota mitjana d'un joc, o buit si no té cap ressenya. */
    OptionalDouble notaMitjana(int jocId);

    /**
     * Les ressenyes amb nota igual o més alta que notaMinima, amb el
     * títol del joc. Ordenades per nota (de més a menys) i per títol.
     */
    List<RessenyaAmbTitol> ambTitol(int notaMinima);

    /** Desa una ressenya nova i la retorna amb l'id que li han donat. */
    Ressenya insereix(Ressenya ressenya);

    /** Canvia la nota d'una ressenya. Retorna false si no existeix. */
    boolean canviaNota(int id, int novaNota);

    /** Esborra una ressenya. Retorna false si no existia. */
    boolean esborra(int id);

    /** Quantes ressenyes hi ha en total. */
    int compta();
}
