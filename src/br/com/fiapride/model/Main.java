package br.com.fiapride.model;

public class Main {
    public static void main(String[] args) {

        Passageiro passageiro = new Passageiro("Lucas", 100.0, "1234");

        if (passageiro.fazerLogin("1234")) {
            System.out.println("Login realizado com sucesso!");
        }

        Veiculo carro = new Carro("ABC1234", "Toyota Corolla", 12);
        Veiculo moto = new Moto("XYZ9999", "Honda CG", 20);

        Viagem viagem1 = new Viagem(passageiro, carro, 10);
        viagem1.exibirResumo();
        viagem1.finalizarViagem();

        System.out.println("Saldo final: R$" + passageiro.getSaldo());

        System.out.println("----------------");

        Viagem viagem2 = new Viagem(passageiro, moto, 5);
        viagem2.exibirResumo();
        viagem2.finalizarViagem();

        System.out.println("Saldo final atualizado: R$" + passageiro.getSaldo());
    }
}