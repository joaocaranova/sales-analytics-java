package pt.ipluso.saed.model;

/**
 * Exceção customizada para sinalizar erros de formato no ficheiro CSV.
 */
public class FormatoDadosInvalidoException extends Exception {

    public FormatoDadosInvalidoException(String mensagem) {
        super(mensagem);
    }

    public FormatoDadosInvalidoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}