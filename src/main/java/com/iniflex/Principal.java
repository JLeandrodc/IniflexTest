package com.iniflex;

import com.iniflex.model.Funcionario;
import com.iniflex.model.Funcao;
import com.iniflex.service.FuncionarioService;
import com.iniflex.util.Formatador;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Principal {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = List.of(
                new Funcionario("Maria",  LocalDate.of(2000,10,18), new BigDecimal("2009.44"), Funcao.OPERADOR),
                new Funcionario("João",   LocalDate.of(1990,5,12),  new BigDecimal("2284.38"), Funcao.OPERADOR),
                new Funcionario("Caio",   LocalDate.of(1961,5,2),   new BigDecimal("9836.14"), Funcao.COORDENADOR),
                new Funcionario("Miguel", LocalDate.of(1988,10,14), new BigDecimal("19119.88"), Funcao.DIRETOR),
                new Funcionario("Alice",  LocalDate.of(1995,1,5),   new BigDecimal("2234.68"), Funcao.RECEPCIONISTA),
                new Funcionario("Heitor", LocalDate.of(1999,11,19), new BigDecimal("1582.72"), Funcao.OPERADOR),
                new Funcionario("Arthur", LocalDate.of(1993,3,31),  new BigDecimal("4071.84"), Funcao.CONTADOR),
                new Funcionario("Laura",  LocalDate.of(1994,7,8),   new BigDecimal("3017.45"), Funcao.GERENTE),
                new Funcionario("Heloísa",LocalDate.of(2003,5,24),  new BigDecimal("1606.85"), Funcao.ELETRICISTA),
                new Funcionario("Helena", LocalDate.of(1996,9,2),   new BigDecimal("2799.93"), Funcao.GERENTE)
        );

        FuncionarioService service = new FuncionarioService(funcionarios);

        // 3.2 remover João
        service.removerPorNome("João");

        // 3.3 imprimir lista original formatada
        System.out.println("=== Lista de Funcionários ===");
        service.listar().forEach(f -> System.out.println(f.getNome() + " | " +
                Formatador.formatarData(f.getDataNascimento()) + " | " +
                Formatador.formatarMoeda(f.getSalario()) + " | " + f.getFuncao()));

        // 3.4 aumento 10%
        service.aplicarAumentoPercentual(0.10);

        // 3.5 agrupar por função
        Map<Funcao, List<Funcionario>> porFuncao = service.agruparPorFuncao();

        // 3.6 imprimir agrupado
        System.out.println("\n=== Funcionários agrupados por função ===");
        porFuncao.forEach((funcao, lista) -> {
            System.out.println("\n" + funcao + ":");
            lista.forEach(f -> System.out.println("  " + f.getNome() + " - R$ " + Formatador.formatarMoeda(f.getSalario())));
        });

        // 3.8 aniversariantes meses 10 e 12
        System.out.println("\n=== Aniversariantes (Outubro e Dezembro) ===");
        service.aniversariantesNosMeses(10, 12)
                .forEach(f -> System.out.println(f.getNome() + " - " + Formatador.formatarData(f.getDataNascimento()).substring(0,5)));

        // 3.9 funcionário mais velho
        service.funcionarioMaisVelho().ifPresent(f -> System.out.println("\nMais velho: " + f.getNome() + " - " + f.getIdade() + " anos"));

        // 3.10 ordenar por nome
        System.out.println("\n=== Ordenado por nome ===");
        service.ordenarPorNome().forEach(f -> System.out.println(f.getNome()));

        // 3.11 total dos salários
        System.out.println("\nTotal dos salários: R$ " + Formatador.formatarMoeda(service.totalSalarios()));

        // 3.12 quantos salários mínimos
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        System.out.println("\n=== Salários mínimos por funcionário ===");
        service.salariosEmSalariosMinimos(salarioMinimo)
                .forEach((nome, qtd) -> System.out.printf("%s ganha %.2f salários mínimos%n", nome, qtd));

        // gerar relatório CSV
        try {
            service.gerarRelatorioCsv("relatorio_funcionarios.txt");
            System.out.println("\nRelatório gerado: relatorio_funcionarios.txt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
