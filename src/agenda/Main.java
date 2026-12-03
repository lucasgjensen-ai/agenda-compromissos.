package agenda;

import agenda.dados.BancoDados;
import agenda.tela.TelaPrincipal;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BancoDados banco = BancoDados.carregar();
            new TelaPrincipal(banco).setVisible(true);
        });
    }
}
