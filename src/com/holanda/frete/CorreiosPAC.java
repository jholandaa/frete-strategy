package com.holanda.frete;

public class CorreiosPAC implements FreteStrategy {
    @Override
    public String nome() { return "Correios PAC"; }

    @Override
    public double calcular(double pesoKg, String cepDestino, double distanciaKm) {
        System.out.println("[CorreiosPAC] Simulando conexão com serviço... sucesso.");
        double taxaFixa = 12.90;
        double porKg = 2.30 * pesoKg;
        double porKm = 0.05 * distanciaKm;
        return taxaFixa + porKg + porKm;
    }
}
