package pt.ipluso.saed.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import pt.ipluso.saed.model.FormatoDadosInvalidoException;
import pt.ipluso.saed.model.Venda;
import pt.ipluso.saed.model.VendaFisica;
import pt.ipluso.saed.model.VendaOnline;

/**
 * Classe responsável pela leitura de ficheiros CSV de vendas.
 * Usa try-with-resources e trata erros comuns de I/O.
 */
public class LeitorCSV {

    /**
     * Lê um ficheiro CSV e converte cada linha num objeto Venda.
     * @param ficheiro o ficheiro CSV a carregar
     * @return lista de vendas
     * @throws IOException se houver erro de leitura
     * @throws FormatoDadosInvalidoException se o formato do CSV estiver errado
     */
    public List<Venda> lerCSV(File ficheiro)
            throws IOException, FormatoDadosInvalidoException {

        List<Venda> vendas = new ArrayList<>();

        if (ficheiro == null || !ficheiro.exists()) {
            throw new IOException("O ficheiro indicado não existe.");
        }
        if (!ficheiro.canRead()) {
            throw new IOException("Sem permissões para ler o ficheiro: " + ficheiro.getName());
        }

        try (BufferedReader br = new BufferedReader(new FileReader(ficheiro))) {
            String linha;
            int numeroLinha = 0;

            while ((linha = br.readLine()) != null) {
                numeroLinha++;

                // Ignora linhas vazias
                if (linha.trim().isEmpty()) {
                    continue;
                }

                // Ignora cabeçalho (primeira linha que contenha "tipo,produto")
                if (numeroLinha == 1 && linha.toLowerCase().startsWith("tipo")) {
                    continue;
                }

                String[] campos = linha.split(",", -1);
                if (campos.length != 7) {
                    throw new FormatoDadosInvalidoException(
                            "Erro na linha " + numeroLinha +
                                    ": número de campos inválido (esperados 7, obtidos " + campos.length + ").");
                }

                try {
                    String tipo = campos[0].trim().toLowerCase();
                    String produto = campos[1].trim();
                    String categoria = campos[2].trim();
                    double valor = Double.parseDouble(campos[3].trim());
                    int quantidade = Integer.parseInt(campos[4].trim());
                    String data = campos[5].trim();
                    String origem = campos[6].trim();

                    if (produto.isEmpty() || categoria.isEmpty() || data.isEmpty() || origem.isEmpty()) {
                        throw new FormatoDadosInvalidoException(
                                "Erro na linha " + numeroLinha + ": existem campos de texto vazios.");
                    }

                    Venda v;
                    if (tipo.equals("online")) {
                        v = new VendaOnline(produto, categoria, valor, quantidade, data, origem);
                    } else if (tipo.equals("fisica") || tipo.equals("física")) {
                        v = new VendaFisica(produto, categoria, valor, quantidade, data, origem);
                    } else {
                        throw new FormatoDadosInvalidoException(
                                "Erro na linha " + numeroLinha +
                                        ": tipo de venda desconhecido '" + tipo + "'.");
                    }
                    vendas.add(v);

                } catch (NumberFormatException e) {
                    throw new FormatoDadosInvalidoException(
                            "Erro na linha " + numeroLinha +
                                    ": valor numérico inválido (" + e.getMessage() + ").", e);
                } catch (IllegalArgumentException e) {
                    throw new FormatoDadosInvalidoException(
                            "Erro na linha " + numeroLinha + ": " + e.getMessage(), e);
                }
            }
        }
        return vendas;
    }
}