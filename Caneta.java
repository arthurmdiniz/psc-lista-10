public class Caneta {
    private String cor;

    public Caneta(String cor) {
        this.cor = cor;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void escrever(String texto) {
        System.out.println("Escrevendo com a caneta cor "+cor+".. Escrito: " + texto);
    }

    public void rabiscar() {
        System.out.println("Rabiscando com a caneta" + cor + "...");
    }
}