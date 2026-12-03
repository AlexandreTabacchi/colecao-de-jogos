package school.sptech;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class JogoDAO {

    public void cadastrar(Jogo jogo) throws SQLException {

        String sql = """
                INSERT INTO jogo
                (titulo, genero, plataforma, anoLancamento,
                 preco, tipo, tipoMidia, estadoConservacao,
                 lojaDigital, tamanhoGB)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, jogo.getTitulo());
            stmt.setString(2, jogo.getGenero().name());
            stmt.setString(3, jogo.getPlataforma());
            stmt.setInt(4, jogo.getAnoLancamento());
            stmt.setDouble(5, jogo.getPreco());
            stmt.setString(6, jogo.getTipo());

            if (jogo instanceof JogoFisico fisico) {

                stmt.setString(7, fisico.getTipoMidia());
                stmt.setString(8, fisico.getEstadoConservacao());
                stmt.setNull(9, Types.VARCHAR);
                stmt.setNull(10, Types.DECIMAL);

            } else if (jogo instanceof JogoDigital digital) {

                stmt.setNull(7, Types.VARCHAR);
                stmt.setNull(8, Types.VARCHAR);
                stmt.setString(9, digital.getLojaDigital());
                stmt.setDouble(10, digital.getTamanhoGB());

            } else {
                throw new IllegalArgumentException("Tipo inválido");
            }

            stmt.executeUpdate();
        }
    }

    public List<Jogo> listar() throws SQLException {
        return consultar("SELECT * FROM jogo ORDER BY id", null);
    }

    public List<Jogo> buscarPorTitulo(String titulo)
            throws SQLException {

        return consultar(
                "SELECT * FROM jogo WHERE titulo LIKE ?",
                "%" + titulo + "%"
        );
    }

    public List<Jogo> buscarPorGenero(Genero genero)
            throws SQLException {

        return consultar(
                "SELECT * FROM jogo WHERE genero = ?",
                genero.name()
        );
    }

    private List<Jogo> consultar(String sql, String parametro)
            throws SQLException {

        List<Jogo> jogos = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            if (parametro != null) {
                stmt.setString(1, parametro);
            }

            try (ResultSet resultado = stmt.executeQuery()) {

                while (resultado.next()) {

                    Integer id = resultado.getInt("id");
                    String titulo = resultado.getString("titulo");

                    Genero genero = Genero.valueOf(
                            resultado.getString("genero"));

                    String plataforma =
                            resultado.getString("plataforma");

                    Integer ano =
                            resultado.getInt("anoLancamento");

                    Double preco =
                            resultado.getDouble("preco");

                    String tipo =
                            resultado.getString("tipo");

                    if ("FISICO".equals(tipo)) {

                        JogoFisico jogo = new JogoFisico(
                                id,
                                titulo,
                                genero,
                                plataforma,
                                ano,
                                preco,
                                resultado.getString("tipoMidia"),
                                resultado.getString("estadoConservacao")
                        );

                        jogos.add(jogo);

                    } else if ("DIGITAL".equals(tipo)) {

                        JogoDigital jogo = new JogoDigital(
                                id,
                                titulo,
                                genero,
                                plataforma,
                                ano,
                                preco,
                                resultado.getString("lojaDigital"),
                                resultado.getDouble("tamanhoGB")
                        );

                        jogos.add(jogo);

                    } else {
                        throw new SQLException(
                                "Tipo inválido para o jogo " + id);
                    }
                }
            }
        }

        return jogos;
    }
}