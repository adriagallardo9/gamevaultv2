package cat.pratfp.gamevault.ressenyes;

/**
 * Error d'accés a dades. Embolcalla la SQLException perquè qui fa
 * servir el DAO no depengui de JDBC.
 */
public class DaoException extends RuntimeException {

    public DaoException(String missatge, Throwable causa) {
        super(missatge, causa);
    }
}
