package br.fiap.games.polido.service;

import br.fiap.games.polido.model.Jogo;
import br.fiap.games.polido.dao.JogoDAO;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class JogoService {

    private static final Set<String> GENEROS_VALIDOS =
            new HashSet<>(Arrays.asList("Aventura", "Ficção", "Gore", "Luta", "FPS"));
    private static final Set<String> STATUS_VALIDOS =
            new HashSet<>(Arrays.asList("Jogando", "Jogando", "Wishlist"));
    private JogoDAO dao = new JogoDAO();


    public void validarJogo(Jogo a) throws SQLException {
        List<Jogo> search= dao.buscarPorNomeLike(a.getTitulo());
        if (search.size() > 0 && search.getFirst().getPlataforma() == a.getPlataforma())
            throw new IllegalArgumentException("jOGO E PLATAFORMA IGUAIS.");
        if (a.getTitulo() == null || a.getTitulo().trim().length() < 3)
            throw new IllegalArgumentException("titulo deve ter ao menos 3 caracteres");
        if (a.getNota() < 0 || a.getNota() > 10)
            throw new IllegalArgumentException("Nota deve estar entre 0 e 10.");
        if (a.getAnoLancamento() > 2025)
            throw new IllegalArgumentException("ano deve ser até 2025");
        if (a.getGenero() == null || !GENEROS_VALIDOS.contains(a.getGenero()))
            throw new IllegalArgumentException("Gênero inválido. Válidos: " + GENEROS_VALIDOS);
        if (!STATUS_VALIDOS.contains(a.getStatus()))
            throw new IllegalArgumentException("Status não existe. Os status válidos são: " + STATUS_VALIDOS);
    }


    public String gerarNickName(Jogo a) {
        String slugNick = a.getTitulo()
                .toLowerCase()
                .replaceAll("[^a-zà-úç\\s]", "")
                .replaceAll("\\s+", ".");
        return slugNick + "_tryharder";
    }


    public double calcularPreco(double base, Jogo a) {
        double preco = base;
        if ("Gore".equals(a.getGenero())) preco *= 0.90; // 10% convênio do curso
        if (a.getNota() >= 7) preco *= 0.85;                // 15% para veteranos
        if (a.getNota() < 5) preco *= 0.80;                 // 20% para menores
        return Math.max(preco, base * 0.5);                   // nunca abaixo de 50% da base
    }


    public String classificarIdade(Jogo a) {
        if ("Gore".equals(a.getGenero())) return "+ 16";
        if ("Luta".equals(a.getGenero())) return "+ 12";
        return "+ 18";
    }
}
