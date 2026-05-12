package org.example;

public class ProducaoCamiseta extends ProcessoProducao {
    @Override
    public String prepararMateriaPrima() {
        return "Cortando malha de algodão";
    }

    @Override
    public String produzir() {
        return "Costurando partes da camiseta";
    }

    @Override
    public String finalizar() {
        return "Pregando etiquetas e dobrando";
    }
}