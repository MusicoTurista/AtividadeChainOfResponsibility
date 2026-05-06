package test;

import main.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AprovadorTest {
    AprovadorGerente gerente;
    AprovadorDiretor diretor;
    AprovadorCeo ceo;

    @BeforeEach
    void setUp(){
        ceo = new AprovadorCeo(null);
        diretor = new AprovadorDiretor(ceo);
        gerente = new AprovadorGerente(diretor);
    }

    @Test
    void deveRetornarGerenteParaValorAte1000(){
        assertEquals("Gerente", gerente.aprovar(1000.0));
    }
    @Test
    void deveRetornarDiretorParaValorAte2000(){
        assertEquals("Diretor", gerente.aprovar(2000.0));
    }
    @Test
    void deveRetornarCEOParaValorAte3000(){
        assertEquals("CEO", gerente.aprovar(3000.0));
    }
    @Test
    void naoDeveAprovarAcimaDe3000(){
        assertEquals("Não aprovado", gerente.aprovar(3000.1));
    }
}
