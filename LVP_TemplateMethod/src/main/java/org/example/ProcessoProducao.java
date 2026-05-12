package org.example;

import java.util.ArrayList;
import java.util.List;

public abstract class ProcessoProducao {

    private List<String> logProcesso = new ArrayList<>();
    public final void executar() {
        logProcesso.add(prepararMateriaPrima());
        logProcesso.add(produzir());
        logProcesso.add(finalizar());
    }

    public abstract String prepararMateriaPrima();
    public abstract String produzir();
    public abstract String finalizar();

    public List<String> getLogProcesso() {
        return logProcesso;
    }
}