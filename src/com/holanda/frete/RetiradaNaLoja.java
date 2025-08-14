package com.holanda.frete;

public class RetiradaNaLoja implements FreteStrategy {
    @Override
    public String nome() { return "Retirada na Loja"; }

    @Override
    public double calcular(double pesoKg, String cepDestino, double distanciaKm) {
        System.out.println("[RetiradaNaLoja] Reservando produto no balcão... pronto.");
        return 0.0; // sem custo de frete
    }
}
