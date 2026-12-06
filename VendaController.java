package pt.ipluso.saed.controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import pt.ipluso.saed.model.FormatoDadosInvalidoException;
import pt.ipluso.saed.model.Venda;
import pt.ipluso.saed.service.AnaliseVendas;
import pt.ipluso.saed.service.LeitorCSV;
import pt.ipluso.saed.service.RelatorioWriter;

/**
 * Controller principal da aplicação.
 * Faz a ligação entre a View (JanelaPrincipal) e o Model/Service.
 */
public class VendaController {

    private List<Venda> vendas;
    private AnaliseVendas analise;
    private LeitorCSV leitor;
    private RelatorioWriter writer;

    public VendaController() {
        this.vendas = new ArrayList<>();
        this.leitor = new LeitorCSV();
        this.writer = new RelatorioWriter();
        this.analise = new AnaliseVendas(this.vendas);
    }

    /**
     * Carrega o ficheiro CSV indicado e atualiza a lista de vendas.
     */
    public void carregarDados(File ficheiro)
            throws IOException, FormatoDadosInvalidoException {
        this.vendas = leitor.lerCSV(ficheiro);
        this.analise = new AnaliseVendas(this.vendas);
    }

    /**
     * Executa a análise e devolve o relatório textual.
     */
    public String executarAnalise() {
        if (vendas == null || vendas.isEmpty()) {
            return "Não existem dados carregados. Por favor, carregue primeiro um ficheiro CSV.";
        }
        return analise.gerarRelatorio();
    }

    /** Sobrecarga: filtra vendas com valor final >= mínimo. */
    public List<Venda> filtrarPorValor(double minimo) {
        return analise.filtrarPorValor(minimo);
    }

    /** Sobrecarga: filtra vendas com valor final entre dois limites. */
    public List<Venda> filtrarPorValor(double minimo, double maximo) {
        return analise.filtrarPorValor(minimo, maximo);
    }

    public List<Venda> filtrarPorCategoria(String categoria) {
        return analise.filtrarPorCategoria(categoria);
    }

    /**
     * Exporta o relatório para o ficheiro indicado.
     */
    public void exportarRelatorio(File ficheiro) throws IOException {
        String conteudo = executarAnalise();
        writer.escreverRelatorio(ficheiro, conteudo);
    }

    public List<Venda> getVendas() {
        return vendas;
    }
}