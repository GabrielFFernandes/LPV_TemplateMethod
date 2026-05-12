package org.example;

public class ProducaoTapete extends ProcessoProducao {
    @Override
    public String prepararMateriaPrima() {
        return "Preparando fios de lã grossa";
    }

    @Override
    public String produzir() {
        return "Tecendo em tear industrial";
    }

    @Override
    public String finalizar() {
        return "Aplicando base antiderrapante";
    }
}