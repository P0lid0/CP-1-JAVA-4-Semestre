package br.fiap.games.polido.view;

import br.fiap.games.polido.dao.AlunoDAO;
import br.edu.exemplo.db.DatabaseInitializer;
import br.fiap.games.polido.model.Jogo;
import br.fiap.games.polido.service.AlunoService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class AlunoView extends JFrame {

    private JTextField txtId = new JTextField(5);
    private JTextField txtNome = new JTextField(20);
    private JTextField txtIdade = new JTextField(5);
    private JComboBox<String> cbCurso = new JComboBox<>(new String[]{
            "Computação", "Engenharia", "Direito", "Administração"
    });
    private JTextField txtBuscar = new JTextField(15);

    private DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Nome", "Idade", "Curso"}, 0);
    private JTable tabela = new JTable(model);

    private AlunoDAO dao = new AlunoDAO();
    private AlunoService service = new AlunoService();

    public AlunoView() {
        super("Cadastro de Alunos - Swing + SQLite + DAO");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5,5,5,5);
        g.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;
        g.gridx=0; g.gridy=y; form.add(new JLabel("ID:"), g);
        g.gridx=1; g.gridy=y; txtId.setEditable(false); form.add(txtId, g);

        y++;
        g.gridx=0; g.gridy=y; form.add(new JLabel("Nome:"), g);
        g.gridx=1; g.gridy=y; form.add(txtNome, g);

        y++;
        g.gridx=0; g.gridy=y; form.add(new JLabel("Idade:"), g);
        g.gridx=1; g.gridy=y; form.add(txtIdade, g);

        y++;
        g.gridx=0; g.gridy=y; form.add(new JLabel("Curso:"), g);
        g.gridx=1; g.gridy=y; form.add(cbCurso, g);

        JPanel botoes = new JPanel();
        JButton btnNovo = new JButton("Novo");
        JButton btnSalvar = new JButton("Salvar");
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnExcluir = new JButton("Excluir");
        botoes.add(btnNovo);
        botoes.add(btnSalvar);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);

        JPanel busca = new JPanel();
        JButton btnBuscar = new JButton("Buscar");
        busca.add(new JLabel("Nome:"));
        busca.add(txtBuscar);
        busca.add(btnBuscar);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);
        add(busca, BorderLayout.WEST);

        // Ações
        btnNovo.addActionListener(e -> limpar());
        btnSalvar.addActionListener(e -> salvar());
        btnAtualizar.addActionListener(e -> atualizar());
        btnExcluir.addActionListener(e -> excluir());
        btnBuscar.addActionListener(e -> buscar());

        carregarTabela();
    }

    private void limpar() {
        txtId.setText("");
        txtNome.setText("");
        txtIdade.setText("");
        cbCurso.setSelectedIndex(0);
        txtNome.requestFocus();
    }

    private Jogo buildFromForm() {
        String nome = txtNome.getText();
        int idade = Integer.parseInt(txtIdade.getText());
        String curso = (String) cbCurso.getSelectedItem();
        Jogo a = new Jogo(nome, idade, curso);
        // Regras de negócio
        service.validarAluno(a);
        return a;
    }

    private void salvar() {
        try {
            Jogo a = buildFromForm();
            dao.criar(a);
            String email = service.gerarEmailInstitucional(a);
            double mensalidade = service.calcularMensalidade(1000.0, a);
            JOptionPane.showMessageDialog(this,
                    "Aluno salvo! Email: " + email + " | Mensalidade: R$ " + String.format("%.2f", mensalidade) +
                            " | Perfil: " + service.classificarIdade(a));
            carregarTabela();
            limpar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizar() {
        try {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Selecione um registro da tabela.");
                return;
            }
            Jogo a = buildFromForm();
            a.setId(Integer.parseInt(txtId.getText()));
            dao.atualizar(a);
            carregarTabela();
            limpar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluir() {
        try {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Selecione um registro da tabela.");
                return;
            }
            int id = Integer.parseInt(txtId.getText());
            dao.deletar(id);
            carregarTabela();
            limpar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscar() {
        try {
            List<Jogo> lista = dao.buscarPorNomeLike(txtBuscar.getText());
            preencherTabela(lista);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao buscar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarTabela() {
        try {
            DatabaseInitializer.ensureCreated();
            List<Jogo> lista = dao.listarTodos();
            preencherTabela(lista);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar tabela: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void preencherTabela(List<Jogo> lista) {
        model.setRowCount(0);
        for (Jogo a : lista) {
            model.addRow(new Object[]{ a.getId(), a.getNome(), a.getIdade(), a.getCurso() });
        }
        // clique para editar
        tabela.getSelectionModel().addListSelectionListener(e -> {
            int i = tabela.getSelectedRow();
            if (i >= 0) {
                txtId.setText(model.getValueAt(i, 0).toString());
                txtNome.setText(model.getValueAt(i, 1).toString());
                txtIdade.setText(model.getValueAt(i, 2).toString());
                cbCurso.setSelectedItem(model.getValueAt(i, 3).toString());
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                DatabaseInitializer.ensureCreated();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Falha ao inicializar banco: " + e.getMessage());
            }
            new AlunoView().setVisible(true);
        });
    }
}
