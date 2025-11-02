public class Lampada {
    private int potencia;
    private String corLuz;
    private int voltagem;
    private boolean acesa;

    public Lampada(int potencia, String corLuz, int voltagem) {
        this.potencia = potencia;
        this.corLuz = corLuz;
        this.voltagem = voltagem;
        this.acesa = false;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public String getCorLuz() {
        return corLuz;
    }

    public void setCorLuz(String corLuz) {
        this.corLuz = corLuz;
    }

    public int getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(int voltagem) {
        this.voltagem = voltagem;
    }

    public boolean getAcesa() {
        return acesa;
    }

    public void setAcesa(boolean acesa) {
        this.acesa = acesa;
    }

    public void acender() {
        System.out.println("A lâmpada "+corLuz+" foi acesa!");       
    }

    public void apagar() {
        System.out.println("A lâmpada "+corLuz+" foi apagada!");
    }
}