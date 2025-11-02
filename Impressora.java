public class Impressora {
    private String tipo;
    private String marca;
    private int velocidadeImpressao;
    private boolean multifuncional;

    public Impressora(String tipo, String marca, int velocidadeImpressao, boolean multifuncional) {
        this.tipo = tipo;
        this.marca = marca;
        this.velocidadeImpressao = velocidadeImpressao;
        this.multifuncional = multifuncional;
    } 

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setMarca(String cor) {
        this.marca = cor;
    }

    public String getMarca() {
        return marca;
    }

    public int getVelocidadeImpressao() {
        return velocidadeImpressao;
    }

    public void setVelocidadeImpressao(int velocidadeImpressao) {
        this.velocidadeImpressao = velocidadeImpressao;
    }

    public boolean getMultifuncional() {
        return multifuncional;
    }

    public void setMultifuncional(boolean multifuncional) {
        this.multifuncional = multifuncional;
    }

    public void imprimir(String documento) {
        System.out.println("Imprimindo documento: " + documento);
    }

    public void digitalizar(String documento) {
        System.out.println("Digitalizando documento: " + documento);
    }

    public void copiar(String documento) {
        System.out.println("Copiando documento: " + documento);
    }

    public void enviarFax(String numero) {
        System.out.println("Enviando fax para " + numero);
    }
}