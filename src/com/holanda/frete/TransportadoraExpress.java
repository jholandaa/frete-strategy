package com.holanda.frete;

public class TransportadoraExpress implements FreteStrategy {
    @Override
    public String nome() { return "Transportadora Express"; }

    @Override
    public double calcular(double pesoKg, String cepDestino, double distanciaKm) {
        System.out.println("[TransportadoraExpress] Estabelecendo túnel seguro TLS... ok.");
        double taxaFixa = 18.50;
        double porKg = 3.10 * pesoKg;
        double porKm = 0.07 * distanciaKm;
        return taxaFixa + porKg + porKm;
    }
}
