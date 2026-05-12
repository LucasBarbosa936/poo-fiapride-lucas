package br.com.fiapride.model;

public abstract class Veiculo {
    private String placa;
    private String modelo;
    protected double consumo;

    public Veiculo() {
    }

    public Veiculo(String placa, String modelo, double consumo) {
        this.placa = placa;
        this.modelo = modelo;
        this.consumo = consumo;
    }

    public String getPlaca() {
        return placa;
    }

    private void setPlaca(String placa) {
        this.placa = placa;
    }

    public void atualizarPlaca(String novaPlaca) {
        if (novaPlaca != null && !novaPlaca.isEmpty()) {
            setPlaca(novaPlaca);
        }
    }

    public String getModelo() {
        return modelo;
    }

    public abstract double calcularAutonomia();

    public abstract String tipoVeiculo();
}