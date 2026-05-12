package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ProducaoTest {

    @org.junit.Test
    public void deveExecutarProcessoCamiseta() {
        ProcessoProducao producao = new ProducaoCamiseta();
        producao.executar();

        List<String> passos = producao.getLogProcesso();

        assertEquals(3, passos.size());
        assertEquals("Cortando malha de algodão", passos.get(0));
        assertEquals("Costurando partes da camiseta", passos.get(1));
        assertEquals("Pregando etiquetas e dobrando", passos.get(2));
    }

    @Test
    public void deveExecutarProcessoTapete() {
        ProcessoProducao producao = new ProducaoTapete();
        producao.executar();

        List<String> passos = producao.getLogProcesso();

        assertEquals(3, passos.size());
        assertEquals("Preparando fios de lã grossa", passos.get(0));
        assertEquals("Tecendo em tear industrial", passos.get(1));
        assertEquals("Aplicando base antiderrapante", passos.get(2));
    }
}