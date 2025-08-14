package com.holanda.frete;

public class Cliente {
    public static void main(String[] args) {
        double peso = 2.8;            // kg
        String cep = "64000-000";
        double distancia = 380.0;     // km

        // Começamos com Correios PAC
        CalculadoraFrete calc = new CalculadoraFrete(new CorreiosPAC());
        imprime(calc, peso, cep, distancia);

        // Troca para Transportadora Express
        calc.setStrategy(new TransportadoraExpress());
        imprime(calc, peso, cep, distancia);

        // Troca para Retirada na Loja
        calc.setStrategy(new RetiradaNaLoja());
        imprime(calc, peso, cep, distancia);

        // Troca para Drone Entrega (extensibilidade)
        calc.setStrategy(new DroneEntrega());
        imprime(calc, peso, cep, distancia);
    }

    private static void imprime(CalculadoraFrete calc,
                                double peso, String cep, double dist) {
        double valor = calc.calcular(peso, cep, dist);
        System.out.printf("Strategy: %s | Peso: %.2fkg | Distância: %.1fkm | CEP: %s | Frete: R$ %.2f%n",
                calc.strategyAtual(), peso, dist, cep, valor);
        System.out.println("------------------------------------------------------------");
    }
}
