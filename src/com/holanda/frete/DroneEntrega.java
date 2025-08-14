package com.holanda.frete;

public class DroneEntrega implements FreteStrategy {
    @Override public String nome() { return "Drone Entrega"; }
    @Override
    public double calcular(double pesoKg, String cepDestino, double distanciaKm) {
        System.out.println("[DroneEntrega] Checando condições de voo... ok.");
        double taxaFixa = 25.00;
        double porKg   = 1.80 * pesoKg;
        double porKm   = 0.10 * distanciaKm;
        return taxaFixa + porKg + porKm;
    }
}
