package services;

import entities.Evento;
import entities.Show;
import entities.Teatro;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class EventoService {
    private List<Evento> eventos = new ArrayList<>();

    public void adicionarEvento(Evento e) {
        eventos.add(e);
    }

    public List<Evento> listarEventosFuturos() {
        return eventos.stream()
                .filter(e -> e.getDataHora().isAfter(LocalDateTime.now()))
                .collect(Collectors.toList());
    }

    public List<Evento> bucasrPorNome(String termo) {
        return eventos.stream()
                .filter(e -> e.getNome().toLowerCase().contains(termo.toLowerCase()))
                .toList();

    }

    public double calcularFaturamentoTotal() {
        return eventos.stream()
                .mapToDouble(Evento::calcularPrecoFinal) // Extrai o preço de cada um
                .sum(); // Soma todos os valores extraídos
    }

    public Map<String, Long> contarEventosPorTipo() {
        return eventos.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getClass().getSimpleName(), // Agrupa pelo nome da classe (Show ou Teatro)
                        Collectors.counting())); // Conta quantos tem em cada grupo
    }

    public void exibirRelatorio(DateTimeFormatter fmt) {
        System.out.println("\n--- RELATÓRIO DE EVENTOS ATUALIZADO ---");

        eventos.stream()
                .sorted(Comparator.comparing(Evento::getDataHora)) // Ordena por data (Cronológico)
                .forEach(e -> {
                    String tipo = e.getClass().getSimpleName(); // Pega se é Show ou Teatro
                    String dataFmt = e.getDataHora().format(fmt);
                    double preco = e.calcularPrecoFinal();

                    System.out.printf("[%s] %s | Data: %s | Preço Final: R$ %.2f%n",
                            tipo, e.getNome(), dataFmt, preco);
                });
    }

    public void salvarRelatorioEmArquivo(String nomeArquivo, DateTimeFormatter fmt) {
        // O try-with-resources abre o arquivo e o fecha sozinho no final!
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo))) {

            writer.println("--- RELATÓRIO DE EVENTOS EXPORTADO ---");

            eventos.stream()
                    .sorted(Comparator.comparing(Evento::getDataHora))
                    .forEach(e -> {
                        String linha = String.format("[%s] %s | Data: %s | Preço: R$ %.2f",
                                e.getClass().getSimpleName(),
                                e.getNome(),
                                e.getDataHora().format(fmt),
                                e.calcularPrecoFinal());
                        writer.println(linha); // Escreve a linha no arquivo .txt
                    });

            System.out.println("\nRelatório salvo com sucesso em: " + nomeArquivo);

        } catch (IOException e) {
            System.err.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }

    public void carregarEventosDeArquivo(String nomeArquivo, DateTimeFormatter fmt) {
        try (Scanner scanner = new Scanner(new File(nomeArquivo))) {
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();
                String[] campos = linha.split(";");

                // Estrutura esperada: TIPO;NOME;LOCAL;DATA;PRECO
                String tipo = campos[0];
                String nome = campos[1];
                String local = campos[2];
                LocalDateTime data = LocalDateTime.parse(campos[3], fmt);
                double preco = Double.parseDouble(campos[4]);

                if (tipo.equalsIgnoreCase("SHOW")) {
                    adicionarEvento(new Show(nome, local, data, preco));
                } else if (tipo.equalsIgnoreCase("TEATRO")) {
                    adicionarEvento(new Teatro(nome, local, data, preco));
                }
            }
            System.out.println("Dados carregados com sucesso do arquivo!");
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado. Começando com lista vazia.");
        } catch (Exception e) {
            System.err.println("Erro ao processar dados do arquivo: " + e.getMessage());
        }
    }

    public void aplicarPromocaoGeral(double porcentagem) {
        eventos.stream()
                .filter(e -> e instanceof Promocional) // Filtra apenas quem assinou o contrato "Promocional"
                .map(e -> (Promocional) e)              // Faz o casting para a interface
                .forEach(p -> p.aplicarDesconto(porcentagem)); // Aplica o desconto

        System.out.println("📢 Desconto de " + porcentagem + "% aplicado aos eventos elegíveis!");
    }
}
