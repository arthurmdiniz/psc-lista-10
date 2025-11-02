public class Relogio {
    private String modelo;
    private String cor;
    private boolean resistenteAgua;

    public Relogio(String modelo, String cor, boolean resistenteAgua) {
        this.modelo = modelo;
        this.cor = cor;
        this.resistenteAgua = resistenteAgua;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public boolean getResistenteAgua() {
        return resistenteAgua;
    }

    public void setResistenteAgua(boolean resistenteAgua) {
        this.resistenteAgua = resistenteAgua;
    }

    public void despertar() {
        System.out.println("Despertador do relgoio "+modelo+" esta despertando.");
    }

}