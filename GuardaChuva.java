public class GuardaChuva {
    private String tamanho;
    private String cor;
    private String material;
    private boolean aberto;

    public GuardaChuva(String tamanho, String cor, String material) {
        this.tamanho = tamanho;
        this.cor = cor;
        this.material = material;
        this.aberto = false;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public void abrir() {
        if (!aberto) {
            aberto = true;
            System.out.println("Guarda-chuva aberto");
        } else {
            System.out.println("O guarda-chuva já está aberto");
        }
    }

    public void fechar() {
        if (aberto) {
            aberto = false;
            System.out.println("Guarda-chuva fechado");
        } else {
            System.out.println("O guarda-chuva já está fechado");
        }
    }
}