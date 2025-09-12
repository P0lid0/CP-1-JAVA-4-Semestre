package br.fiap.games.polido.dao;

import br.fiap.games.polido.model.Jogo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JogoDAO {

    public void criar(Jogo a) throws SQLException {
        String sql = "INSERT INTO jogos (id, titulo, genero, plataforma, status, anoLancamento, nota, skill_needed) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, a.getId());
            ps.setString(2, a.getTitulo());
            ps.setString(3, a.getGenero());
            ps.setString(4, a.getPlataforma());
            ps.setString(5, a.getStatus());
            ps.setInt(6, a.getAnoLancamento());
            ps.setInt(7, a.getNota());
            ps.setInt(5, a.getSkill_needed());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) a.setId(rs.getInt(1));
            }
        }
    }

    public Jogo buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, Titulo, genero, plataforma, FROM jogos WHERE id = ?";
        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    return map(rs);
            }
        }
        return null;
    }

    public List<Jogo> buscarPorGenero(String genero) throws SQLException {
        String sql = "SELECT * FROM jogos WHERE genero = ? ORDER BY id";
        List<Jogo> lista = new ArrayList<>();

        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, genero); // Define o parâmetro do WHERE

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(map(rs)); // map(rs) transforma a linha em um objeto Jogo
                }
            }
        }

        return lista;
    }

    public List<Jogo> buscarPorPlataforma(String plataforma) throws SQLException {
        String sql = "SELECT * FROM jogos WHERE plataforma = ? ORDER BY id";
        List<Jogo> lista = new ArrayList<>();

        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, plataforma);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(map(rs));
                }
            }
        }

        return lista;
    }

    public List<Jogo> buscarPorStatus(String status) throws SQLException {
        String sql = "SELECT * FROM jogos WHERE status = ? ORDER BY id";
        List<Jogo> lista = new ArrayList<>();

        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, status);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(map(rs));
                }
            }
        }

        return lista;
    }


    public List<Jogo> listarTodos() throws SQLException {
        String sql = "SELECT * FROM jogos ORDER BY id";
        List<Jogo> lista = new ArrayList<>();
        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        }
        return lista;
    }

    public void atualizar(Jogo a) throws SQLException {
        String sql = "UPDATE jogos SET titulo=?, nota=?, skill_needed=? WHERE id=?";
        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, a.getTitulo());
            ps.setInt(2, a.getNota());
            ps.setInt(3, a.getSkill_needed());
            ps.setInt(4, a.getId());
            ps.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM jogos WHERE id=?";
        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    /**
     * @param genero
     * @return
     * @throws SQLException
     */
    public long contarConcluidosPorGenero(String genero) throws SQLException {
        String sql = "SELECT COUNT(*) FROM jogo WHERE genero = ? AND WHERE status = 'Concluído'";
        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, genero);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        }
    }

    /**
     * @param plataforma
     * @return
     * @throws SQLException
     */
    public long contarConcluidosPorPlataforma(String plataforma) throws SQLException {
        String sql = "SELECT COUNT(*) FROM jogo WHERE plataforma = ? AND WHERE status = 'Concluído'";
        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, plataforma);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        }
    }


    public List<Jogo> buscarPorNomeLike(String termo) throws SQLException {
        String sql = "SELECT id, titulo, nota, genero FROM jogos WHERE titulo LIKE ? ORDER BY titulo";
        List<Jogo> lista = new ArrayList<>();
        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + termo + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(map(rs));
            }
        }
        return lista;
    }

    public long contarPorGenero(String genero) throws SQLException {
        String sql = "SELECT COUNT(*) FROM jogos WHERE genero = ?";
        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, genero);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        }
    }

    public Integer SkillMaxima() throws SQLException {
        String sql = "SELECT MAX(skill_needed) FROM jogos";
        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? (Integer) rs.getInt(1) : null;
        }
    }

    public Double mediaNotaPorGenero(String genero) throws SQLException {
        String sql = "SELECT AVG(nota) FROM alunos WHERE genero = ?";
        try (Connection c = Conexao.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, genero);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getDouble(1) : null;
            }
        }
    }

    private Jogo map(ResultSet rs) throws SQLException {
        return new Jogo(
                rs.getInt("id"),
                rs.getString("titulo"),
                rs.getString("genero"),
                rs.getString("plataforma"),
                rs.getString("status"),
                rs.getInt("anoLancamento"),
                rs.getInt("nota"),
                rs.getInt("skill_needed"));
    }

}
