package br.com.fiapride.model;

public class Carro extends Veiculo {

    public Carro(String placa, String modelo, double consumo) {
        super(placa, modelo, consumo);
    }

    @Override
    public double calcularAutonomia() {
        return consumo * 10;
    }

    @Override
    public String tipoVeiculo() {
        return "Carro";
    }
}