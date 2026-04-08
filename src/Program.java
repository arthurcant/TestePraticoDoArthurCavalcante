import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Funcionario> lista = new ArrayList<Funcionario>();
		
		Funcionario maria = new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador");
		Funcionario joao = new Funcionario("Joao", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador");
		Funcionario caio = new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador");
		Funcionario miguel = new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor");
		Funcionario alice = new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista");
		Funcionario heitor = new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador");
		Funcionario arthur = new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador");
		Funcionario laura = new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente");
		Funcionario heloisa = new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista");
		Funcionario helena = new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente");
		
		// 3.1 – Inserir todos os funcionários, na mesma ordem e informações da tabela acima. 0 9
		lista.add(maria);
		lista.add(joao);
		lista.add(caio);
		lista.add(miguel);
		lista.add(alice);
		lista.add(heitor);
		lista.add(arthur);
		lista.add(laura);
		lista.add(heloisa);
		lista.add(helena);
		
		NumberFormat formato = NumberFormat.getInstance(new Locale("pt", "BR"));
		
		// 3.2 – Remover o funcionário “João” da lista.
		lista.remove(1);
		
		//	3.3 – Imprimir todos os funcionários com todas suas informações, sendo que:
		// informação de data deve ser exibido no formato dd/mm/aaaa;
		// informação de valor numérico deve ser exibida no formatado com separador de milhar como ponto e decimal como vírgula.
		System.out.print("3.3 – Imprimir todos os funcionários com todas suas informações, sendo que:\n");
		System.out.print("informação de data deve ser exibido no formato dd/mm/aaaa;\n");
		System.out.print("informação de valor numérico deve ser exibida no formatado com separador de milhar como ponto e decimal como vírgula.\n");
		
		for(int i = 0; i < lista.size(); i++) {
			System.out.print("===========================\n");
			System.out.print("Nome: " + lista.get(i).Nome + "\n");
			System.out.print("Data de nascimento: " + lista.get(i).DataNascimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "\n");
			System.out.print("Salário: " + formato.format(lista.get(i).Salario) + "\n");
			System.out.print("Função: " + lista.get(i).Funcao + "\n");
			System.out.print("===========================");
		}
		
		//3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
		System.out.print("\n\n3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.\n");
		for(int i = 0; i < lista.size(); i++) {
			System.out.print("===========================\n");
			System.out.print("Nome: " + lista.get(i).Nome + "\n");
			System.out.print("Data de nascimento: " + lista.get(i).DataNascimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "\n");
			System.out.print("Salário com aumento de 10%: " + formato.format(salarioNovo10porcento(lista.get(i).Salario)) + "\n");
			System.out.print("Função: " + lista.get(i).Funcao + "\n");
			System.out.print("===========================\n\n");
		}
		
		// 3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
		// 3.6 – Imprimir os funcionários, agrupados por função.
		System.out.print("\n\n3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.\n");
		System.out.print("3.6 – Imprimir os funcionários, agrupados por função.\n");
		agrupaPorMap(lista);
		
		//3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.
		agrupaPorMap2(lista);
		
		//3.9 – Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
		System.out.print("\n\n3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.\n");
		agrupaPorMap3(lista);
		
		//3.10 – Imprimir a lista de funcionários por ordem alfabética.
		System.out.print("\n\n3.10 – Imprimir a lista de funcionários por ordem alfabética.\n");
		ordenarPorNome(lista);
		
		//3.11 – Imprimir o total dos salários dos funcionários.
		System.out.print("\n\n3.11 – Imprimir o total dos salários dos funcionários.\n");
		somarTodosOsSalarios(lista);
		
		//3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
		System.out.print("\n\n3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.\n");
		salariosMinimos(lista);
	}
	
	public static BigDecimal salarioNovo10porcento(BigDecimal salario) {
		BigDecimal desconto = salario.multiply(new BigDecimal("0.1"));
	    return salario.subtract(desconto);
	}
	
	public static void agrupaPorMap(List<Funcionario> funcionarioLista) {
		Map<String, List<Funcionario>> agrupado = 
				funcionarioLista.stream()
				.collect(Collectors.groupingBy(f -> f.Funcao));
		
		agrupado.forEach((funcao, funcionarios) -> {
		    System.out.println("Função: " + funcao);
		    
		    for (Funcionario f : funcionarios) {
		        System.out.println(" - " + f.Nome);
		    }
		});
	}
	
	public static void agrupaPorMap2(List<Funcionario> funcionarioLista) {
		Map<String, List<Funcionario>> agrupado = 
				funcionarioLista.stream()
		        .filter(f -> 
		            f.DataNascimento.getMonth() == Month.OCTOBER ||
		            f.DataNascimento.getMonth() == Month.DECEMBER
		        )
		        .collect(Collectors.groupingBy(f -> f.Funcao));
		
		System.out.println("\n\n\n===========================");   
		System.out.println("Funcionários que fazem aniversário em outubro e Dezembro ");
		agrupado.forEach((funcao, funcionarios) -> {
		    for (Funcionario f : funcionarios) {
		        System.out.println(" - " + f.Nome);
		    }
		System.out.println("===========================");
		});
	}
	
	public static void agrupaPorMap3(List<Funcionario> funcionarioLista) {
		Funcionario maisVelho = funcionarioLista.stream()
		        .min(Comparator.comparing(f -> f.DataNascimento))
		        .orElse(null);

		    if (maisVelho != null) {
		        int idade = Period.between(maisVelho.DataNascimento, LocalDate.now()).getYears();

		        System.out.println("Funcionário mais velho:");
		        System.out.println("Nome: " + maisVelho.Nome);
		        System.out.println("Idade: " + idade);
		    }
	}
		    
    public static void ordenarPorNome(List<Funcionario> funcionarioLista) {

        System.out.println("\n\n===========================");
        System.out.println("Funcionários em ordem alfabética:");

        funcionarioLista.stream()
            .sorted(Comparator.comparing(f -> f.Nome))
            .forEach(f -> System.out.println(" - " + f.Nome));

        System.out.println("===========================");
    }
    
    public static void somarTodosOsSalarios(List<Funcionario> funcionarioLista) {

        BigDecimal total = BigDecimal.ZERO;

        for (Funcionario f : funcionarioLista) {
            total = total.add(f.Salario);
        }

        System.out.println("Total dos salários: " + total);
    }
    
    public static void salariosMinimos(List<Funcionario> funcionarioLista) {

        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        System.out.println("===========================");
        System.out.println("Quantidade de salários mínimos por funcionário:");

        for (Funcionario f : funcionarioLista) {

            BigDecimal qtdSalarios = f.Salario.divide(
                salarioMinimo, 
                2, // casas decimais
                java.math.RoundingMode.HALF_UP
            );

            System.out.println(f.Nome + " ganha " + qtdSalarios + " salários mínimos");
        }

        System.out.println("===========================");
    }
    
	
	
	

}
