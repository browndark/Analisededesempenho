import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Exercicio3 {
    public static void main(String[] args) {
        // Lista de avaliações
        List<Avaliacao> avaliacoes = Arrays.asList(
                new Avaliacao("Bernardo", 8.5, "TI"),
                new Avaliacao("Bruno", 7.0, "RH"),
                new Avaliacao("Gui", 9.0, "TI"),
                new Avaliacao("Diego", 6.5, "TI"),
                new Avaliacao("Elisa", 8.0, "RH")
        );

        // Definindo o departamento a ser analisado
        String departamentoEscolhido = "ti";

        // 1. Filtrar avaliações do departamento escolhido
        List<Avaliacao> depto = avaliacoes.stream()
                .filter(a -> a.departamento.equals(departamentoEscolhido))
                .collect(Collectors.toList());
        System.out.println("Avaliações do departamento " + departamentoEscolhido + ": " + depto);

        // 2. Mapear apenas nomes dos funcionários
        List<String> nomes = depto.stream()
                .map(a -> a.nomeFuncionario)
                .collect(Collectors.toList());
        System.out.println("Nomes: " + nomes);

        // 3. Calcular a média das notas
        double media = depto.stream()
                .mapToDouble(a -> a.nota)
                .average()
                .orElse(0.0);
        System.out.println("Média das notas: " + media);

        // 4. Imprimir nomes dos funcionários com nota acima da média
        List<String> acimaDaMedia = depto.stream()
                .filter(a -> a.nota > media)
                .map(a -> a.nomeFuncionario)
                .collect(Collectors.toList());
        System.out.println("Funcionários acima da média: " + acimaDaMedia);
    }
}