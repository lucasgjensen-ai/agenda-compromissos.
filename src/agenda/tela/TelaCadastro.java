package agenda.tela;

import agenda.dados.BancoDados;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** Classe base das telas: formulário em cima, botões e tabela embaixo. */
public abstract class TelaCadastro extends JPanel {
    protected final BancoDados banco;
    private final JPanel formulario = new JPanel(new GridBagLayout());
    private final DefaultTableModel modeloTabela;
    private final JTable tabela;
    private int linhas = 0;

    protected TelaCadastro(BancoDados banco, String... colunas) {
        super(new BorderLayout(8, 8));
        this.banco = banco;
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
        tabela = new JTable(modeloTabela);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getSelectionModel().addListSelectionListener(evento -> {
            if (!evento.getValueIsAdjusting() && tabela.getSelectedRow() >= 0) {
                preencherCampos(tabela.getSelectedRow());
            }
        });

        JButton novo = new JButton("Novo");
        JButton salvar = new JButton("Salvar");
        JButton excluir = new JButton("Excluir");
        novo.addActionListener(evento -> limpar());
        salvar.addActionListener(evento -> {
            if (gravar(tabela.getSelectedRow())) {
                banco.salvar();
                atualizar();
            }
        });
        excluir.addActionListener(evento -> confirmarExclusao());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botoes.add(novo);
        botoes.add(salvar);
        botoes.add(excluir);

        JPanel topo = new JPanel(new BorderLayout());
        topo.add(formulario, BorderLayout.CENTER);
        topo.add(botoes, BorderLayout.SOUTH);

        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
    }

    protected void adicionarCampo(String rotulo, JComponent campo) {
        GridBagConstraints posicao = new GridBagConstraints();
        posicao.gridy = linhas++;
        posicao.insets = new Insets(3, 3, 3, 3);
        posicao.anchor = GridBagConstraints.WEST;
        formulario.add(new JLabel(rotulo), posicao);
        posicao.weightx = 1;
        posicao.fill = GridBagConstraints.HORIZONTAL;
        formulario.add(campo, posicao);
    }

    private void confirmarExclusao() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            avisar("Selecione um registro na tabela.");
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(this, "Excluir o registro selecionado?",
                "Confirmação", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION && excluir(linha)) {
            banco.salvar();
            atualizar();
        }
    }

    /** Recarrega a tabela e limpa o formulário. */
    public void atualizar() {
        modeloTabela.setRowCount(0);
        preencherTabela(modeloTabela);
        limpar();
    }

    private void limpar() {
        tabela.clearSelection();
        limparCampos();
    }

    protected void avisar(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem);
    }

    // Cada tela implementa do seu jeito (polimorfismo)
    protected abstract void preencherTabela(DefaultTableModel modelo);
    protected abstract void preencherCampos(int linha);
    protected abstract void limparCampos();
    /** linha = -1 significa novo registro. Retorna true se gravou. */
    protected abstract boolean gravar(int linha);
    protected abstract boolean excluir(int linha);
}
