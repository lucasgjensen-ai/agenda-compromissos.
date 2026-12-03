package agenda.tela;

import agenda.dados.BancoDados;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;

public class TelaPrincipal extends JFrame {
    public TelaPrincipal(BancoDados banco) {
        super("Agenda de Compromissos");

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Contatos", new TelaContato(banco));
        abas.addTab("Locais", new TelaLocal(banco));
        abas.addTab("Compromissos", new TelaCompromisso(banco));
        abas.addChangeListener(evento -> ((TelaCadastro) abas.getSelectedComponent()).atualizar());

        add(abas);
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
