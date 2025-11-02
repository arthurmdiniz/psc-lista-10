public class Cadeira {
    private String material;
    private String cor;
    private double altura;

    public Cadeira(String material, String cor, double altura) {
        this.material = material;
        this.cor = cor;
        this.altura = altura;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void subir() {
        System.out.println("Cadeira subiu.");
    }

    public void descer() {
        System.out.println("Cadeira desceu.");

    }

}