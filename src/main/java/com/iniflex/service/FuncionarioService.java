package com.iniflex.service;

import com.iniflex.model.Funcionario;
import com.iniflex.model.Funcao;
import com.iniflex.util.Formatador;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Serviços relacionados ao processamento de funcionários.
 */
public class FuncionarioService {
    private final List<Funcionario> funcionarios;

    public FuncionarioService(List<Funcionario> funcionarios) {
        this.funcionarios = new ArrayList<>(Objects.requireNonNull(funcionarios));
    }

    public List<Funcionario> listar() {
        return Collections.unmodifiableList(funcionarios);
    }

    public void removerPorNome(String nome) {
        funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase(nome));
    }

    public void aplicarAumentoPercentual(double percentual) {
        BigDecimal fator = BigDecimal.valueOf(1.0 + percentual);
        funcionarios.forEach(f -> f.setSalario(f.getSalario().multiply(fator)));
    }

    public Map<Funcao, List<Funcionario>> agruparPorFuncao() {
        return funcionarios.stream().collect(Collectors.groupingBy(Funcionario::getFuncao));
    }

    public List<Funcionario> aniversariantesNosMeses(Integer... meses) {
        Set<Integer> s = Arrays.stream(meses).collect(Collectors.toSet());
        return funcionarios.stream()
                .filter(f -> s.contains(f.getDataNascimento().getMonthValue()))
                .collect(Collectors.toList());
    }

    public Optional<Funcionario> funcionarioMaisVelho() {
        return funcionarios.stream().min(Comparator.comparing(Funcionario::getDataNascimento));
    }

    public List<Funcionario> ordenarPorNome() {
        return funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .collect(Collectors.toList());
    }

    public BigDecimal totalSalarios() {
        return funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<String, Double> salariosEmSalariosMinimos(BigDecimal salarioMinimo) {
        return funcionarios.stream()
                .collect(Collectors.toMap(
                        Funcionario::getNome,
                        f -> f.getSalario().divide(salarioMinimo, 2, BigDecimal.ROUND_HALF_UP).doubleValue()
                ));
    }

    /**
     * Gera um relatório CSV simples: relatorio_funcionarios.txt
     */
    public void gerarRelatorioCsv(String path) throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            pw.println("NOME;DATA_NASC;SALARIO;FUNCAO");
            funcionarios.forEach(f -> pw.printf("%s;%s;%s;%s%n",
                    f.getNome(),
                    Formatador.formatarData(f.getDataNascimento()),
                    Formatador.formatarMoeda(f.getSalario()),
                    f.getFuncao()));
        }
    }
}
