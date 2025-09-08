package br.fiap.games.polido.test;

import br.fiap.games.polido.model.Jogo;
import br.fiap.games.polido.service.AlunoService;

public class AlunoTeste {
    public static void main(String[] args) {
        AlunoService service = new AlunoService();

        // 1) Validação
        Jogo valido = new Jogo("Maria da Silva", 20, "Computação");
        service.validarAluno(valido);

        // 2) Email institucional
        String email = service.gerarEmailInstitucional(valido);
        assert email.endsWith("@faculdade.edu.br");

        // 3) Mensalidade
        double mensal = service.calcularMensalidade(1000.0, valido); // deve aplicar 10% por curso
        assert mensal <= 1000.0 && mensal >= 500.0;

        // 4) Classificação
        String perfil = service.classificarIdade(valido);
        assert "ADULTO".equals(perfil);

        System.out.println("Todos os testes de regras de negócio passaram!");
    }
}
