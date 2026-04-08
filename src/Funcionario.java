import java.math.BigDecimal;
import java.time.LocalDate;

public class Funcionario extends Pessoa {
	
	public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao ) {
		super(nome, dataNascimento);
		Salario = salario;
		Funcao = funcao;
	}
	
	public BigDecimal Salario;
	public String Funcao;
}
