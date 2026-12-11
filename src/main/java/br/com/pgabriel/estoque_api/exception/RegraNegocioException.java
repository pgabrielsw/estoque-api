package br.com.pgabriel.estoque_api.exception;

public class RegraNegocioException extends RuntimeException {

    private final CodigoErro codigoErro;

    public RegraNegocioException(CodigoErro codigoErro) {
        super(codigoErro.getMensagem());
        this.codigoErro = codigoErro;
    }

    public CodigoErro getCodigoErro() {
        return codigoErro;
    }
}