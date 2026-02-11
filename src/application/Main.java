package application;

import services.EventoService;
import entities.Show;
import entities.Teatro;
import exceptions.DataInvalidaException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        EventoService service = new EventoService();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String caminhoArquivo = "data/relatorio_eventos.txt";

        System.out.println("=== SISTEMA EVENTFLOW INICIADO ===\n");

        // Carregar dados existentes
        service.carregarEventosDeArquivo(caminhoArquivo, formatador);

        try {
            // Adicionar novos eventos
            // Se o arquivo já tiver dados, eles serão somados a estes aqui
            LocalDateTime dataNovoShow = LocalDateTime.of(2026, 12, 25, 20, 0);
            service.adicionarEvento(new Show("Show de Natal", "Praça Central", dataNovoShow, 0.0));

            // Exemplo de teatro
            LocalDateTime dataPeca = LocalDateTime.of(2026, 6, 10, 19, 0);
            service.adicionarEvento(new Teatro("Auto da Compadecida", "Teatro Municipal", dataPeca, 40.0));

        } catch (DataInvalidaException e) {
            System.err.println("Erro ao cadastrar evento: " + e.getMessage());
        }

        // Processamento com Programação Funcional (Relatório e Cálculos)
        service.exibirRelatorio(formatador);

        double total = service.calcularFaturamentoTotal();
        System.out.printf("\nFATURAMENTO TOTAL ESTIMADO: R$ %.2f%n", total);

        // Salvar estado atualizado (Persistência)
        service.salvarRelatorioEmArquivo(caminhoArquivo, formatador);

        // Aplica 20% de desconto em tudo que for Promocional usando Stream
        System.out.println("\n Aplicando promoção de Black Friday (20%)...");
        service.aplicarPromocaoGeral(20.0);

        // Mostra o relatório de novo para ver os preços atualizados
        service.exibirRelatorio(formatador);

        System.out.println("\n=== SISTEMA ENCERRADO COM SUCESSO ===");

    }
}