
Projeto: Cadastro de Alunos - Swing + SQLite + DAO
Estrutura:
  src/br/edu/exemplo/...
Requisitos:
  - JDK 8+
  - sqlite-jdbc (org.xerial:sqlite-jdbc) no classpath
Como compilar (linha de comando):
  javac -d out $(find src -name "*.java")
  java -cp out:sqlite-jdbc.jar view.br.fiap.games.polido.AlunoView
Observações:
  - O arquivo banco.sqlite será criado automaticamente pelo programa se não existir.
  - A classe Conexao referencia 'banco.sqlite' no diretório atual.
