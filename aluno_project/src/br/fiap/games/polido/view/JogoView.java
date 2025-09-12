package br.fiap.games.polido.view;

import br.fiap.games.polido.dao.JogoDAO;
import br.fiap.games.polido.db.CreateTable;
import br.fiap.games.polido.model.Jogo;
import br.fiap.games.polido.service.JogoService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class JogoView extends JFrame {

    private JTextField txtId = new JTextField(5);
    private JTextField txtTitulo = new JTextField(20);
    private JTextField txtNota = new JTextField(5);
    private JComboBox<String> cbPlataforma = new JComboBox<>(new String[]{
            "PC", "Console", "Mobile"
    });
    private JComboBox<String> cbGenero = new JComboBox<>(new String[]{
            "Gore", "Luta", "Aventura", "FPS"
    });
    private JComboBox<String> cbStatus = new JComboBox<>(new String[]{
            "Jogando", "Wishlist", "Concluido"
    });
    private JTextField txtAnoLancamento = new JTextField(5);
    private JTextField txtSkillNeeded = new JTextField(5);
    private JTextField txtBuscar = new JTextField(15);

    private DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Nome", "Idade", "Curso"}, 0);
    private JTable tabela = new JTable(model);

    private JogoDAO dao = new JogoDAO();
    private JogoService service = new JogoService();

    public JogoView() {
        super("Busca de jogos - Swing + SQLite + DAO");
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
        g.gridx=0; g.gridy=y; form.add(new JLabel("Titulo:"), g);
        g.gridx=1; g.gridy=y; form.add(txtTitulo, g);

        y++;
        g.gridx=0; g.gridy=y; form.add(new JLabel("Nota:"), g);
        g.gridx=1; g.gridy=y; form.add(txtNota, g);

        y++;
        g.gridx=0; g.gridy=y; form.add(new JLabel("Genero:"), g);
        g.gridx=1; g.gridy=y; form.add(cbGenero, g);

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
        busca.add(new JLabel("Titulo:"));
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
        txtTitulo.setText("");
        txtNota.setText("");
        cbGenero.setSelectedIndex(0);
        txtTitulo.requestFocus();
        txtSkillNeeded.setText("");
        txtAnoLancamento.setText("");
    }

    private Jogo buildFromForm() throws SQLException {
        String titulo = txtTitulo.getText();
        int nota = Integer.parseInt(txtNota.getText());
        String genero = (String) cbGenero.getSelectedItem();
        int AnoLancamento = Integer.parseInt(txtAnoLancamento.getText());
        int skill = Integer.parseInt(txtSkillNeeded.getText());
        String plataforma = (String) cbPlataforma.getSelectedItem();
        String status = (String) cbStatus.getSelectedItem();
        Jogo a = new Jogo (titulo,  genero, plataforma, status, AnoLancamento, nota, skill);
        // Regras de negócio
        try {
            service.validarJogo(a);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return a;
    }

    private void salvar() {
        try {
            Jogo a = buildFromForm();
            dao.criar(a);
            String nick = service.gerarNickName(a);
            double preco= service.calcularPreco(100.0, a);
            JOptionPane.showMessageDialog(this,
                    "Jogo salvo! Nick: " + nick + " | Preço: R$ " + String.format("%.2f", preco) +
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
            CreateTable.ensureCreated();
            List<Jogo> lista = dao.listarTodos();
            preencherTabela(lista);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar tabela: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void preencherTabela(List<Jogo> lista) {
        model.setRowCount(0);
        for (Jogo j : lista) {
            model.addRow(new Object[] { j.getId(), j.getTitulo(), j.getGenero(), j.getPlataforma(), j.getStatus(),
                    j.getNota(), j.getAnoLancamento(), j.getSkill_needed() });
        }
        // clique para editar
        tabela.getSelectionModel().addListSelectionListener(e -> {
            int i = tabela.getSelectedRow();
            if (i >= 0) {
                txtId.setText(model.getValueAt(i, 0).toString());
                txtTitulo.setText(model.getValueAt(i, 1).toString());
                cbGenero.setSelectedItem(model.getValueAt(i, 2).toString());
                cbPlataforma.setSelectedItem(model.getValueAt(i, 3).toString());
                cbStatus.setSelectedItem(model.getValueAt(i, 4).toString());
                txtNota.setText(model.getValueAt(i, 5).toString());
                txtAnoLancamento.setText(model.getValueAt(i, 6).toString());
                txtSkillNeeded.setText(model.getValueAt(i, 7).toString());
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                CreateTable.ensureCreated();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Falha ao inicializar banco: " + e.getMessage());
            }
            new JogoView().setVisible(true);
        });
    }
}
