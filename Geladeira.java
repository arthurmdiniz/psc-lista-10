public class Geladeira {
    private int capacidade;
    private String cor;
    private int voltagem;
    private String tipoDegelo;


     public Geladeira(int capacidade, String cor, int voltagem, String tipoDegelo) {
        this.capacidade = capacidade;
        this.cor = cor;
        this.voltagem = voltagem;
        this.tipoDegelo = tipoDegelo;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(int voltagem) {
        this.voltagem = voltagem;
    }

    public String getTipoDegelo() {
        return tipoDegelo;
    }

    public void setTipoDegelo(String tipoDegelo) {
        this.tipoDegelo = tipoDegelo;
    }

    public void resfriar() {
        System.out.println("Resfriando alimentos...");
    }

    public void congelar() {
        System.out.println("Congelando alimentos...");
    }

}
