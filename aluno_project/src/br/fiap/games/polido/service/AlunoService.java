package br.fiap.games.polido.service;

import br.fiap.games.polido.model.Jogo;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class AlunoService {

    private static final Set<String> CURSOS_VALIDOS =
            new HashSet<>(Arrays.asList("Computação", "Engenharia", "Direito", "Administração"));

    /**
     * 1) Validação de regras de negócio
     */
    public void validarAluno(Jogo a) {
        if (a.getNome() == null || a.getNome().trim().length() < 3)
            throw new IllegalArgumentException("Nome deve ter ao menos 3 caracteres.");
        if (a.getIdade() < 16 || a.getIdade() > 120)
            throw new IllegalArgumentException("Idade deve estar entre 16 e 120.");
        if (a.getCurso() == null || !CURSOS_VALIDOS.contains(a.getCurso()))
            throw new IllegalArgumentException("Curso inválido. Válidos: " + CURSOS_VALIDOS);
    }

    /**
     * 2) Geração de e-mail institucional
     */
    public String gerarEmailInstitucional(Jogo a) {
        String slugNome = a.getNome()
                .toLowerCase()
                .replaceAll("[^a-zà-úç\\s]", "")
                .replaceAll("\\s+", ".");
        return slugNome + "@faculdade.edu.br";
    }

    /**
     * 3) Cálculo de mensalidade com regras simples de desconto
     */
    public double calcularMensalidade(double base, Jogo a) {
        double preco = base;
        if ("Computação".equals(a.getCurso())) preco *= 0.90; // 10% convênio do curso
        if (a.getIdade() >= 40) preco *= 0.85;                // 15% para veteranos
        if (a.getIdade() < 18) preco *= 0.80;                 // 20% para menores
        return Math.max(preco, base * 0.5);                   // nunca abaixo de 50% da base
    }

    /**
     * 4) Classificação etária (perfil)
     */
    public String classificarIdade(Jogo a) {
        if (a.getIdade() < 18) return "JOVEM";
        if (a.getIdade() < 40) return "ADULTO";
        return "SÊNIOR";
    }
}
