package com.iniflex.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Funcionario extends Pessoa {
    private BigDecimal salario;
    private final Funcao funcao;

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, Funcao funcao) {
        super(nome, dataNascimento);
        this.salario = Objects.requireNonNull(salario);
        this.funcao = Objects.requireNonNull(funcao);
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = Objects.requireNonNull(salario);
    }

    public Funcao getFuncao() {
        return funcao;
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s",
                getNome(),
                com.iniflex.util.Formatador.formatarData(getDataNascimento()),
                com.iniflex.util.Formatador.formatarMoeda(getSalario()),
                getFuncao());
    }
}
