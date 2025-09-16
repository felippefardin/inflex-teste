import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {
        public static void main(String[] args) {
                List<Funcionario> f = new ArrayList<>();

                // Inserir funcionários
                f.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
                f.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
                f.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
                f.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
                f.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
                f.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
                f.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
                f.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
                f.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
                f.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

                // Remover João
                f.removeIf(func -> func.getNome().equals("João"));

                // Imprimir todos os funcionários
                System.out.println("Lista de funcionários:");
                f.forEach(System.out::println);

                // Aplicar aumento de 10%
                f.forEach(func -> func.setSalario(func.getSalario().multiply(new BigDecimal("1.10"))));
                System.out.println("\nApós aumento de 10%:");
                f.forEach(System.out::println);

                // Agrupar por função
                Map<String, List<Funcionario>> agrupados = f.stream()
                                .collect(Collectors.groupingBy(Funcionario::getFuncao));

                System.out.println("\nFuncionários agrupados por função:");
                agrupados.forEach((funcao, lista) -> {
                        System.out.println(funcao + ":");
                        lista.forEach(System.out::println);
                });

                // Aniversariantes em outubro e dezembro
                System.out.println("\nAniversariantes em outubro e dezembro:");
                f.stream()
                                .filter(func -> func.getDataNascimento().getMonthValue() == 10
                                                || func.getDataNascimento().getMonthValue() == 12)
                                .forEach(System.out::println);

                // Funcionário com maior idade
                Funcionario maisVelho = Collections.min(f, Comparator.comparing(Funcionario::getDataNascimento));
                int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
                System.out.println("\nFuncionário com maior idade:");
                System.out.println(maisVelho.getNome() + " | Idade: " + idade);

                // Lista por ordem alfabética
                System.out.println("\nLista por ordem alfabética:");
                f.stream()
                                .sorted(Comparator.comparing(Funcionario::getNome))
                                .forEach(System.out::println);

                // Total de salários
                BigDecimal totalSalarios = f.stream()
                                .map(Funcionario::getSalario)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);
                NumberFormat formato = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
                System.out.println("\nTotal de salários: " + formato.format(totalSalarios));

                // Salários mínimos
                BigDecimal salarioMinimo = new BigDecimal("1212.00");
                System.out.println("\nQuantos salários mínimos cada funcionário ganha:");
                f.forEach(func -> {
                        BigDecimal qtd = func.getSalario().divide(salarioMinimo, 2, BigDecimal.ROUND_HALF_UP);
                        System.out.println(func.getNome() + ": " + qtd + " salários mínimos");
                });
        }
}
