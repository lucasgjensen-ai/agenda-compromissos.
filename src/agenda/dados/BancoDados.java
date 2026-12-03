package agenda.dados;

import agenda.modelo.Compromisso;
import agenda.modelo.Contato;
import agenda.modelo.Local;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/** Guarda as listas do sistema e grava tudo em um arquivo. */
public class BancoDados implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String ARQUIVO = "agenda.dat";

    private final List<Contato> contatos = new ArrayList<>();
    private final List<Local> locais = new ArrayList<>();
    private final List<Compromisso> compromissos = new ArrayList<>();

    public List<Contato> getContatos() { return contatos; }
    public List<Local> getLocais() { return locais; }
    public List<Compromisso> getCompromissos() { return compromissos; }

    public boolean contatoEmUso(Contato contato) {
        return compromissos.stream().anyMatch(compromisso -> compromisso.getContato() == contato);
    }

    public boolean localEmUso(Local local) {
        return compromissos.stream().anyMatch(compromisso -> compromisso.getLocal() == local);
    }

    public void salvar() {
        try (ObjectOutputStream saida = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            saida.writeObject(this);
        } catch (IOException erro) {
            throw new UncheckedIOException("Não foi possível salvar os dados.", erro);
        }
    }

    public static BancoDados carregar() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) {
            return new BancoDados();
        }
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (BancoDados) entrada.readObject();
        } catch (IOException | ClassNotFoundException erro) {
            // Para não sobrescrever um arquivo com problema, o programa é interrompido
            throw new IllegalStateException("Não foi possível ler o arquivo " + ARQUIVO, erro);
        }
    }
}
