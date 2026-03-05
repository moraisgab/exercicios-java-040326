package exercicio04;

public class Carro {
    String placa;
    String modelo;
    static int totalCarros;

    public Carro (String placa, String modelo){
        this.placa = placa;
        this.modelo = modelo;
        totalCarros++;
    }



}
