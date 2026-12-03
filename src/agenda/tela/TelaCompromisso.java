package agenda.tela;

import agenda.dados.BancoDados;
import agenda.modelo.Compromisso;
import agenda.modelo.Contato;
import agenda.modelo.Local;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TelaCompromisso extends TelaCadastro {
    // STRICT recusa datas que não existem, como 31/02
    private static final DateTimeFormatter DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm");

    private final JComboBox<Contato> contato = new JComboBox<>();
    private final JComboBox<Local> local = new JComboBox<>();
    private final JTextField data = new JTextField(10);
    private final JTextField hora = new JTextField(5);
    private final JTextField observacao = new JTextField(25);

    public TelaCompromisso(BancoDados banco) {
        super(banco, "Data", "Hora", "Contato", "Local", "Observação");
        adicionarCampo("Contato:", contato);
        adicionarCampo("Local:", local);
        adicionarCampo("Data (dd/mm/aaaa):", data);
        adicionarCampo("Hora (hh:mm):", hora);
        adicionarCampo("Observação:", observacao);
        atualizar();
    }

    @Override
    public void atualizar() {
        // Recarrega as listas, pois pode haver cadastros novos nas outras abas
        if (contato != null) { // ainda é null durante o construtor da classe base
            contato.removeAllItems();
            banco.getContatos().forEach(contato::addItem);
            local.removeAllItems();
            banco.getLocais().forEach(local::addItem);
            super.atualizar();
        }
    }

    @Override
    protected void preencherTabela(DefaultTableModel modelo) {
        for (Compromisso compromisso : banco.getCompromissos()) {
            modelo.addRow(new Object[]{
                compromisso.getData().format(DATA),
                compromisso.getHora().format(HORA),
                compromisso.getContato().getNome(),
                compromisso.getLocal().getNome(),
                compromisso.getObservacao()
            });
        }
    }

    @Override
    protected void preencherCampos(int linha) {
        Compromisso compromisso = banco.getCompromissos().get(linha);
        contato.setSelectedItem(compromisso.getContato());
        local.setSelectedItem(compromisso.getLocal());
        data.setText(compromisso.getData().format(DATA));
        hora.setText(compromisso.getHora().format(HORA));
        observacao.setText(compromisso.getObservacao());
    }

    @Override
    protected void limparCampos() {
        contato.setSelectedIndex(-1);
        local.setSelectedIndex(-1);
        data.setText("");
        hora.setText("");
        observacao.setText("");
    }

    @Override
    protected boolean gravar(int linha) {
        Contato contatoEscolhido = (Contato) contato.getSelectedItem();
        Local localEscolhido = (Local) local.getSelectedItem();
        if (contatoEscolhido == null || localEscolhido == null) {
            avisar("Selecione o contato e o local.");
            return false;
        }

        LocalDate dataInformada;
        LocalTime horaInformada;
        try {
            dataInformada = LocalDate.parse(data.getText().trim(), DATA);
            horaInformada = LocalTime.parse(hora.getText().trim(), HORA);
        } catch (DateTimeParseException erro) {
            avisar("Data ou hora inválida. Exemplo: 15/12/2026 e 19:30.");
            return false;
        }

        if (linha < 0) {
            banco.getCompromissos().add(new Compromisso(contatoEscolhido, localEscolhido,
                    dataInformada, horaInformada, observacao.getText().trim()));
        } else {
            Compromisso compromisso = banco.getCompromissos().get(linha);
            compromisso.setContato(contatoEscolhido);
            compromisso.setLocal(localEscolhido);
            compromisso.setData(dataInformada);
            compromisso.setHora(horaInformada);
            compromisso.setObservacao(observacao.getText().trim());
        }
        return true;
    }

    @Override
    protected boolean excluir(int linha) {
        banco.getCompromissos().remove(linha);
        return true;
    }
}
