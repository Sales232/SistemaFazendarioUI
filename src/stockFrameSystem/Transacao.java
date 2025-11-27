package stockFrameSystem;

// Classe de transação
public class Transacao {
    public String date;
    public String type;
    public String description;
    public double value;

    public Transacao(String date, String type, String description, double value) {
        this.date = date;
        this.type = type;
        this.description = description;
        this.value = value;
    }
}
