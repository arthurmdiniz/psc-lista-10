public class Televisao {
    private int tamanho;
    private String resolucao;
    private String tipoTela;
    private String marca;


    public Televisao(int tamanho, String resolucao, String tipoTela, String marca) {
        this.tamanho = tamanho;
        this.resolucao = resolucao;
        this.tipoTela = tipoTela;
        this.marca = marca;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
    }

    public String getResolucao() {
        return resolucao;
    }

    public void setResolucao(String resolucao) {
        this.resolucao = resolucao;
    }

    public String getTipoTela() {
        return tipoTela;
    }

    public void setTipoTela(String tipoTela) {
        this.tipoTela = tipoTela;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void ligar() {
        System.out.println("TV "+marca+" ligada");
    }

    public void desligar() {
        System.out.println("TV "+marca+" desligada");
    }

    public void ajustarVolume(int novoVolume) {
        System.out.println("Volume alterado. Novo volume: " + novoVolume);
    }

}