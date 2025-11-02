public class ListaX {
    public static void main(String[] args) {
        System.out.println("\n--- Classe Carro ---");
        Carro carro = new Carro("Prata", "Etios", "Toyota", "Gasolina", 2017, "ABC-1234");

        System.out.println("Marca: " + carro.getMarca());
        System.out.println("Modelo: " + carro.getModelo());
        System.out.println("Cor: " + carro.getCor());
        System.out.println("Ano: " + carro.getAno());
        System.out.println("Combustível: " + carro.getCombustivel());
        System.out.println("Placa: " + carro.getPlaca());
        carro.ligar();
        carro.acelerar();
        carro.frear();
        carro.desligar();

        System.out.println("\n--- Classe Geladeira ---");

        Geladeira geladeira = new Geladeira(300, "Branca", 220, "Frost Free");

        System.out.println("Capacidade: " + geladeira.getCapacidade() + " litros");
        System.out.println("Cor: " + geladeira.getCor());
        System.out.println("Voltagem: " + geladeira.getVoltagem() + "V");
        System.out.println("Tipo de Degelo: " + geladeira.getTipoDegelo());
        geladeira.resfriar();
        geladeira.congelar();

        System.out.println("\n--- Classe Cadeira ---");

        Cadeira cadeira = new Cadeira("Couro", "Preta", 1.2);

        System.out.println("Material: " + cadeira.getMaterial());
        System.out.println("Cor: " + cadeira.getCor());
        System.out.println("Altura: " + cadeira.getAltura() + " metros");
        cadeira.subir();
        cadeira.descer();

        System.out.println("\n--- Classe Lampada ---");
        Lampada lampada = new Lampada(9, "Amarela", 110);

        System.out.println("Potência: " + lampada.getPotencia() + "W");
        System.out.println("Cor da Luz: " + lampada.getCorLuz());
        System.out.println("Voltagem: " + lampada.getVoltagem() + "V");
        lampada.acender();
        lampada.apagar();

        System.out.println("\n--- Classe Relogio ---");

        Relogio relogio = new Relogio("Digital", "Preto", true);
        
        System.out.println("Modelo: " + relogio.getModelo());
        System.out.println("Cor: " + relogio.getCor());
        System.out.println("Resistente à Água: " + relogio.getResistenteAgua());
        relogio.despertar();

        System.out.println("\n--- Classe Bicicleta ---");

        Bicicleta bicicleta = new Bicicleta("Prata", "Speed", 700,"Ferradura");
        
        System.out.println("Cor: " + bicicleta.getCor());
        System.out.println("Tamanho do Aro: " + bicicleta.getTamanhoAro());
        System.out.println("Tipo de Freio: " + bicicleta.getTipoFreio());
        System.out.println("Categoria: " + bicicleta.getCategoria());
        bicicleta.pedalar();
        bicicleta.frear();
        bicicleta.trocarMarcha(5);

        System.out.println("\n--- Classe Televisão ---");

        Televisao televisao = new Televisao(40, "FullHD", "Led", "TCL");
        System.out.println("Tamanho: " + televisao.getTamanho() + " polegadas");
        System.out.println("Resolução: " + televisao.getResolucao());
        System.out.println("Tipo de Tela: " + televisao.getTipoTela());
        System.out.println("Marca: " + televisao.getMarca());
        televisao.ligar();
        televisao.ajustarVolume(15);
        televisao.desligar();

        System.out.println("\n--- Classe Caneta ---");

        Caneta caneta = new Caneta("Azul");    
        System.out.println("Cor da Caneta: " + caneta.getCor());
        caneta.escrever("Olá, mundo!");
        caneta.rabiscar();

        System.out.println("\n--- Guarda-chuva ---");

        GuardaChuva guardaChuva = new GuardaChuva("Médio", "preto", "Pano");
        System.out.println("Tamanho: " + guardaChuva.getTamanho());
        System.out.println("Cor: " + guardaChuva.getCor());
        System.out.println("Material: " + guardaChuva.getMaterial());
        guardaChuva.abrir();
        guardaChuva.fechar();

        System.out.println("\n--- Guarda-impressora ---");

        Impressora impressora = new Impressora("Lase", "HP", 120, true);
        System.out.println("Tipo: " + impressora.getTipo());
        System.out.println("Marca: " + impressora.getMarca());
        System.out.println("Velocidade: " + impressora.getVelocidadeImpressao() + " ppm");
        System.out.println("Multifuncional: " + impressora.getMultifuncional());
        impressora.copiar( "OlaMundo.txt");
        impressora.imprimir("OlaMundo.txt");
        impressora.digitalizar( "OlaMundo.txt");
        impressora.enviarFax("(31)3368-6000");
        
    }
}
