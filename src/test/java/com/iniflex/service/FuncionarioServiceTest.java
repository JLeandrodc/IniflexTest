package com.iniflex.service;

import com.iniflex.model.Funcionario;
import com.iniflex.model.Funcao;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FuncionarioServiceTest {

    @Test
    void deveAumentarSalarioEm10Porcento() {
        Funcionario f = new Funcionario("Teste", LocalDate.of(1990,1,1), new BigDecimal("1000.00"), Funcao.OPERADOR);
        FuncionarioService service = new FuncionarioService(List.of(f));
        service.aplicarAumentoPercentual(0.10);
        assertEquals(new BigDecimal("1100.00"), f.getSalario().setScale(2));
    }
}
