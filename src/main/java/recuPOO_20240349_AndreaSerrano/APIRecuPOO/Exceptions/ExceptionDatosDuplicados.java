package recuPOO_20240349_AndreaSerrano.APIRecuPOO.Exceptions;

import lombok.Getter;

public class ExceptionDatosDuplicados extends RuntimeException {
    @Getter
    public String datosDuplicados;
    public ExceptionDatosDuplicados(String message) {
        super(message);
    }
}
