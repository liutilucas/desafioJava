import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Comparator;

public class Principal {

    public static void main(String[] args) {

        // 3.1 - Inserir todos os funcionários
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("1911.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        // 3.2 - Remover o funcionário "João" da lista
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals("João"));

        // 3.3 - Imprimir todos os funcionários
        System.out.println("Lista de Funcionários");
        funcionarios.forEach(funcionario -> {
            System.out.println("Nome: " + funcionario.getNome());
            System.out.println("Data de Nascimento: " + funcionario.getDataNascimentoFormatada());
            System.out.println("Salário: " + funcionario.getSalarioFormatado());
            System.out.println("Função: " + funcionario.getFuncao());
            System.out.println("--------------------");
        });

        // 3.4 - Os funcionários recebem 10% de aumento de salário
        System.out.println("\nAumento de 10% nos Salários");
        funcionarios.forEach(funcionario -> {
            BigDecimal salarioAtual = funcionario.getSalario();
            BigDecimal aumento = salarioAtual.multiply(new BigDecimal("0.10"));
            BigDecimal novoSalario = salarioAtual.add(aumento);
            funcionario.setSalario(novoSalario);
        });

        // Imprimir a lista novamente com os salários atualizados
        System.out.println("\nLista de Funcionários com Salários Atualizados");
        funcionarios.forEach(funcionario -> {
            System.out.println("Nome: " + funcionario.getNome());
            System.out.println("Salário: " + funcionario.getSalarioFormatado());
            System.out.println("--------------------");
        });

        // 3.5 - Agrupar os funcionários por função
        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        // 3.6 - Imprimir os funcionários agrupados por função
        System.out.println("\nFuncionários Agrupados por Função");
        funcionariosPorFuncao.forEach((funcao, lista) -> {
            System.out.println("\nFunção: " + funcao);
            lista.forEach(funcionario -> System.out.println("  - " + funcionario.getNome()));
        });

        // 3.7 - Imprimir os funcionários que fazem aniversário no mês 10 e 12
        System.out.println("\nAniversariantes de Outubro e Dezembro");
        funcionarios.stream()
                .filter(funcionario -> funcionario.getDataNascimento().getMonthValue() == 10 || funcionario.getDataNascimento().getMonthValue() == 12)
                .forEach(funcionario -> System.out.println("Nome: " + funcionario.getNome() + ", Data de Nascimento: " + funcionario.getDataNascimentoFormatada()));

        // 3.8 - Imprimir o funcionário com a maior idade
        System.out.println("\nFuncionário com a Maior Idade");
        funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .ifPresent(funcionario -> {
                    long idade = ChronoUnit.YEARS.between(funcionario.getDataNascimento(), LocalDate.now());
                    System.out.println("Nome: " + funcionario.getNome() + ", Idade: " + idade + " anos");
                });

        // 3.9 - Imprimir a lista de funcionários por ordem alfabética
        System.out.println("\nLista de Funcionários em Ordem Alfabética");
        funcionarios.sort(Comparator.comparing(Funcionario::getNome));
        funcionarios.forEach(funcionario -> System.out.println("Nome: " + funcionario.getNome()));

        // 3.10 - Imprimir o total dos salários
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("\nTotal dos Salários");
        System.out.println("Soma total dos salários: " + totalSalarios.setScale(2, BigDecimal.ROUND_HALF_UP));

        // 3.12 - Imprimir quantos salários mínimos ganha cada funcionário
        System.out.println("\nSalários em Mínimos");
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        funcionarios.forEach(funcionario -> {
            BigDecimal salariosMinimos = funcionario.getSalario().divide(salarioMinimo, 2, BigDecimal.ROUND_HALF_UP);
            System.out.println(funcionario.getNome() + " ganha " + salariosMinimos + " salários mínimos.");
        });
    }
}