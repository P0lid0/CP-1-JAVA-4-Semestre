package br.fiap.games.polido.test;

import br.fiap.games.polido.model.Jogo;
import br.fiap.games.polido.service.JogoService;

import java.sql.SQLException;

public class JogoTeste {
    public static void main(String[] args) throws SQLException {
        JogoService service = new JogoService();


        Jogo valido = new Jogo(1,                         // id
                "The Last Hope",
                "Gore",
                "PC",
                "Ativo",
                2022,
                8,
                3);
        try {
            service.validarJogo(valido);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        // 2)
        String Nick = service.gerarNickName(valido);
        assert Nick.endsWith("_tryharder");

        // 3) Mensalidade
        double price = service.calcularPreco(100.0, valido);
        assert price <= 100.0 && price >= 50.0;

        // 4) Classificação
        String perfil = service.classificarIdade(valido);
        assert "+ 12".equals(perfil);

        System.out.println("Todos os testes de regras de negócio passaram!");
    }
}
