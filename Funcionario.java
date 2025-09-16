import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.util.Locale;

public class Funcionario extends Pessoa {
    private BigDecimal salario;
    private String funcao;

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getFuncao() {
        return funcao;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // Definindo explicitamente a localidade brasileira
        Locale brasil = new Locale("pt", "BR");
        NumberFormat formatoSalario = NumberFormat.getCurrencyInstance(brasil);

        return getNome() + " | " + getDataNascimento().format(formatoData) + " | " +
                formatoSalario.format(salario) + " | " + funcao;
    }
}
