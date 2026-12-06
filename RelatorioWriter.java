package pt.ipluso.saed.service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Classe responsável por escrever o relatório textual num ficheiro TXT.
 * Usa try-with-resources para garantir o fecho automático do ficheiro.
 */
public class RelatorioWriter {

    /**
     * Escreve o conteúdo do relatório num ficheiro de texto.
     * @param ficheiro ficheiro destino
     * @param conteudo texto do relatório
     * @throws IOException se houver erro de escrita
     */
    public void escreverRelatorio(File ficheiro, String conteudo) throws IOException {
        if (ficheiro == null) {
            throw new IOException("O ficheiro de destino é nulo.");
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ficheiro))) {
            bw.write(conteudo);
            bw.flush();
        } catch (IOException e) {
            throw new IOException("Erro ao escrever o relatório em '"
                    + ficheiro.getAbsolutePath() + "': " + e.getMessage(), e);
        }
    }
}