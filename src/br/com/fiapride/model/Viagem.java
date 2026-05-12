package br.com.fiapride.model;

public class Viagem {
    private Passageiro solicitante;
    private Veiculo veiculo;
    private double distancia;

    public Viagem(Passageiro solicitante, Veiculo veiculo, double distancia) {
        this.solicitante = solicitante;
        this.veiculo = veiculo;
        this.distancia = distancia;
    }

    // Inovação 1: cálculo dinâmico de tarifa
    public double calcularTarifa() {
        return distancia * 3.5;
    }

    // Inovação 2: cashback
    public double gerarCashback() {
        return calcularTarifa() * 0.10;
    }

    public void finalizarViagem() {
        double tarifa = calcularTarifa();
        solicitante.descontarSaldo(tarifa);
        solicitante.adicionarSaldo(gerarCashback());
    }

    public void exibirResumo() {
        System.out.println("Passageiro: " + solicitante.getNome());
        System.out.println("Veículo: " + veiculo.getModelo());
        System.out.println("Tipo: " + veiculo.tipoVeiculo());
        System.out.println("Tarifa: R$" + calcularTarifa());
        System.out.println("Cashback: R$" + gerarCashback());
    }
}