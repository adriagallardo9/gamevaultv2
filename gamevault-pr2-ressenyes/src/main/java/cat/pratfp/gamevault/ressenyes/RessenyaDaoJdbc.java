package cat.pratfp.gamevault.ressenyes;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

/** El COM: el RessenyaDao fet amb JDBC i MariaDB. */
public class RessenyaDaoJdbc implements RessenyaDao {

    private static final String COLUMNES =
            "id, joc_id, jugador_id, nota, comentari, data";

    private final Connection con;

    /** El DAO rep la connexió: qui l'obre és qui la tanca. */
    public RessenyaDaoJdbc(Connection con) {
        this.con = con;
    }

    @Override
    public List<Ressenya> perJoc(int jocId) {
        // FORAT 2: les ressenyes d'un joc ordenades per data
        String sql = "SELECT " + COLUMNES
                + " FROM ressenya WHERE joc_id = ? ORDER BY data";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jocId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Ressenya> ressenyes = new ArrayList<>();
                while (rs.next()) {
                    ressenyes.add(aRessenya(rs));
                }
                return ressenyes;
            }
        } catch (SQLException e) {
            throw new DaoException(
                    "No s'han pogut llegir les ressenyes del joc " + jocId, e);
        }
    }

    @Override
    public OptionalDouble notaMitjana(int jocId) {
        // FORAT 3: AVG torna NULL si el joc no té cap ressenya
        String sql = "SELECT AVG(nota) FROM ressenya WHERE joc_id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, jocId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                double mitjana = rs.getDouble(1);
                if (rs.wasNull()) {
                    return OptionalDouble.empty();
                }
                return OptionalDouble.of(mitjana);
            }
        } catch (SQLException e) {
            throw new DaoException(
                    "No s'ha pogut calcular la nota mitjana del joc " + jocId,
                    e);
        }
    }

    @Override
    public List<RessenyaAmbTitol> ambTitol(int notaMinima) {
        // FORAT 4: JOIN de ressenya i joc per tenir el títol
        String sql = "SELECT j.titol, r.nota, r.comentari"
                + " FROM ressenya r JOIN joc j ON r.joc_id = j.id"
                + " WHERE r.nota >= ?"
                + " ORDER BY r.nota DESC, j.titol";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, notaMinima);
            try (ResultSet rs = ps.executeQuery()) {
                List<RessenyaAmbTitol> resultat = new ArrayList<>();
                while (rs.next()) {
                    resultat.add(new RessenyaAmbTitol(
                            rs.getString("titol"),
                            rs.getInt("nota"),
                            rs.getString("comentari")));
                }
                return resultat;
            }
        } catch (SQLException e) {
            throw new DaoException(
                    "No s'han pogut llegir les ressenyes amb nota mínima "
                    + notaMinima, e);
        }
    }

    @Override
    public Ressenya insereix(Ressenya r) {
        // FORAT 5: INSERT i recuperació de la clau generada
        String sql = "INSERT INTO ressenya (joc_id, jugador_id, nota,"
                + " comentari, data) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql,
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.jocId());
            ps.setInt(2, r.jugadorId());
            ps.setInt(3, r.nota());
            if (r.comentari() == null) {
                ps.setNull(4, Types.VARCHAR);
            } else {
                ps.setString(4, r.comentari());
            }
            ps.setDate(5, Date.valueOf(r.data()));
            ps.executeUpdate();
            try (ResultSet claus = ps.getGeneratedKeys()) {
                if (!claus.next()) {
                    throw new SQLException(
                            "La base de dades no ha tornat cap id");
                }
                return r.ambId(claus.getInt(1));
            }
        } catch (SQLException e) {
            throw new DaoException("No s'ha pogut desar la ressenya", e);
        }
    }

    @Override
    public boolean canviaNota(int id, int novaNota) {
        // FORAT 6: true si l'UPDATE ha tocat una fila
        String sql = "UPDATE ressenya SET nota = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, novaNota);
            ps.setInt(2, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DaoException(
                    "No s'ha pogut canviar la nota de la ressenya " + id, e);
        }
    }

    @Override
    public boolean esborra(int id) {
        // FORAT 7: true si el DELETE ha tocat una fila
        String sql = "DELETE FROM ressenya WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DaoException(
                    "No s'ha pogut esborrar la ressenya " + id, e);
        }
    }

    @Override
    public int compta() {
        String sql = "SELECT COUNT(*) FROM ressenya";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        } catch (SQLException e) {
            throw new DaoException("No s'han pogut comptar les ressenyes",
                    e);
        }
    }

    /** Converteix la fila actual del ResultSet en una Ressenya. */
    private Ressenya aRessenya(ResultSet rs) throws SQLException {
        return new Ressenya(
                rs.getInt("id"),
                rs.getInt("joc_id"),
                rs.getInt("jugador_id"),
                rs.getInt("nota"),
                rs.getString("comentari"),
                rs.getObject("data", LocalDate.class));
    }
}
