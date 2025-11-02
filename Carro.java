public class Carro {
    private String cor;
    private String modelo;
    private String marca;
    private String combustivel;
    private int ano;
    private String placa;


    public Carro(String cor, String modelo, String marca, String combustivel, int ano, String placa) {
        this.cor = cor;
        this.modelo = modelo;
        this.marca = marca;
        this.combustivel = combustivel;
        this.ano = ano;
        this.placa = placa;    
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCombustivel() {
        return combustivel;
    }

    public void setCombustivel(String combustivel) {
        this.combustivel = combustivel;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void ligar() {
        System.out.println("O carro " + modelo + " está ligado.");
    }

    public void desligar() {
        System.out.println("O carro " + modelo + " está desligado.");
    }

    public void acelerar() {
        System.out.println("O carro " + modelo + " está acelerando.");
    }

    public void frear() {
        System.out.println("O carro " + modelo + " está freando.");
    }

    public void buzinar() {
        System.out.println("O carro " + modelo + " está buzinando.");
    }


}