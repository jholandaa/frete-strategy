package com.holanda.frete;

public interface FreteStrategy {
    String nome();
    double calcular(double pesoKg, String cepDestino, double distanciaKm);
}
