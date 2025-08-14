 package com.holanda.frete;

public class CalculadoraFrete {
    private FreteStrategy strategy;

    public CalculadoraFrete(FreteStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(FreteStrategy strategy) {
        this.strategy = strategy;
    }

    public double calcular(double pesoKg, String cepDestino, double distanciaKm) {
        if (strategy == null) throw new IllegalStateException("Strategy não definida");
        return strategy.calcular(pesoKg, cepDestino, distanciaKm);
    }

   public String strategyAtual() {
    if (strategy != null) {
        return strategy.nome();
    }
    return "<nenhuma>";
}

}
