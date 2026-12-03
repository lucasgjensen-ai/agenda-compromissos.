package agenda.tela;

import agenda.dados.BancoDados;
import agenda.modelo.Contato;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class TelaContato extends TelaCadastro {
    private final JTextField nome = new JTextField(25);
    private final JTextField telefone = new JTextField(25);
    private final JTextField email = new JTextField(25);

    public TelaContato(BancoDados banco) {
        super(banco, "Nome", "Telefone", "E-mail");
        adicionarCampo("Nome:", nome);
        adicionarCampo("Telefone:", telefone);
        adicionarCampo("E-mail:", email);
        atualizar();
    }

    @Override
    protected void preencherTabela(DefaultTableModel modelo) {
        for (Contato contato : banco.getContatos()) {
            modelo.addRow(new Object[]{contato.getNome(), contato.getTelefone(), contato.getEmail()});
        }
    }

    @Override
    protected void preencherCampos(int linha) {
        Contato contato = banco.getContatos().get(linha);
        nome.setText(contato.getNome());
        telefone.setText(contato.getTelefone());
        email.setText(contato.getEmail());
    }

    @Override
    protected void limparCampos() {
        nome.setText("");
        telefone.setText("");
        email.setText("");
    }

    @Override
    protected boolean gravar(int linha) {
        if (nome.getText().trim().isEmpty()) {
            avisar("Informe o nome do contato.");
            return false;
        }
        if (linha < 0) {
            banco.getContatos().add(new Contato(nome.getText().trim(),
                    telefone.getText().trim(), email.getText().trim()));
        } else {
            Contato contato = banco.getContatos().get(linha);
            contato.setNome(nome.getText().trim());
            contato.setTelefone(telefone.getText().trim());
            contato.setEmail(email.getText().trim());
        }
        return true;
    }

    @Override
    protected boolean excluir(int linha) {
        if (banco.contatoEmUso(banco.getContatos().get(linha))) {
            avisar("Este contato está em um compromisso e não pode ser excluído.");
            return false;
        }
        banco.getContatos().remove(linha);
        return true;
    }
}
