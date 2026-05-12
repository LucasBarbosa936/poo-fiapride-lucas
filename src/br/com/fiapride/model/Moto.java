package br.com.fiapride.model;

public class Moto extends Veiculo {

    public Moto(String placa, String modelo, double consumo) {
        super(placa, modelo, consumo);
    }

    @Override
    public double calcularAutonomia() {
        return consumo * 15;
    }

    @Override
    public String tipoVeiculo() {
        return "Moto";
    }
}