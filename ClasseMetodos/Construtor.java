package ClasseMetodos;

public class Construtor {
    public int CodigoCidade;
    public String NomeCidade;
    public int QTDAcidentes;
    
    public Construtor() {
        this(0, "", 0);
    }
    
    public Construtor(int CC, String NC, int QTD) {
        this.CodigoCidade = CC;
        this.NomeCidade = NC;
        this.QTDAcidentes = QTD;
    }
}
