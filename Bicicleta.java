public class Bicicleta {
    private String cor;
    private String categoria;
    private int tamanhoAro;
    private String tipoFreio;

    public Bicicleta(String cor, String categoria, int tamanhoAro, String tipoFreio) {
        this.cor = cor;
        this.categoria = categoria;
        this.tamanhoAro = tamanhoAro;
        this.tipoFreio = tipoFreio;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getTamanhoAro() {
        return tamanhoAro;
    }

    public void setTamanhoAro(int tamanhoAro) {
        this.tamanhoAro = tamanhoAro;
    }

    public String getTipoFreio() {
        return tipoFreio;
    }

    public void setTipoFreio(String tipoFreio) {
        this.tipoFreio = tipoFreio;
    }

    public void pedalar() {
        System.out.println("Pedalando...");
    }

    public void frear() {
        System.out.println("Freando...");
    }

    public void trocarMarcha(int novaMarcha) {
        System.out.println("Marcha alterada. Nova marcha: "+ novaMarcha);

    }
}