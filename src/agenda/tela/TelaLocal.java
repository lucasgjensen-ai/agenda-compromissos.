package agenda.tela;

import agenda.dados.BancoDados;
import agenda.modelo.Local;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class TelaLocal extends TelaCadastro {
    private final JTextField nome = new JTextField(25);
    private final JTextField endereco = new JTextField(25);

    public TelaLocal(BancoDados banco) {
        super(banco, "Nome", "Endereço");
        adicionarCampo("Nome:", nome);
        adicionarCampo("Endereço:", endereco);
        atualizar();
    }

    @Override
    protected void preencherTabela(DefaultTableModel modelo) {
        for (Local local : banco.getLocais()) {
            modelo.addRow(new Object[]{local.getNome(), local.getEndereco()});
        }
    }

    @Override
    protected void preencherCampos(int linha) {
        Local local = banco.getLocais().get(linha);
        nome.setText(local.getNome());
        endereco.setText(local.getEndereco());
    }

    @Override
    protected void limparCampos() {
        nome.setText("");
        endereco.setText("");
    }

    @Override
    protected boolean gravar(int linha) {
        if (nome.getText().trim().isEmpty()) {
            avisar("Informe o nome do local.");
            return false;
        }
        if (linha < 0) {
            banco.getLocais().add(new Local(nome.getText().trim(), endereco.getText().trim()));
        } else {
            Local local = banco.getLocais().get(linha);
            local.setNome(nome.getText().trim());
            local.setEndereco(endereco.getText().trim());
        }
        return true;
    }

    @Override
    protected boolean excluir(int linha) {
        if (banco.localEmUso(banco.getLocais().get(linha))) {
            avisar("Este local está em um compromisso e não pode ser excluído.");
            return false;
        }
        banco.getLocais().remove(linha);
        return true;
    }
}
