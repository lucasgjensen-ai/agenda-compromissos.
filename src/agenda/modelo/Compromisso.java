package agenda.modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class Compromisso implements Serializable {
    private static final long serialVersionUID = 1L;

    private Contato contato;
    private Local local;
    private LocalDate data;
    private LocalTime hora;
    private String observacao;

    public Compromisso(Contato contato, Local local, LocalDate data, LocalTime hora, String observacao) {
        this.contato = contato;
        this.local = local;
        this.data = data;
        this.hora = hora;
        this.observacao = observacao;
    }

    public Contato getContato() { return contato; }
    public void setContato(Contato contato) { this.contato = contato; }
    public Local getLocal() { return local; }
    public void setLocal(Local local) { this.local = local; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}
