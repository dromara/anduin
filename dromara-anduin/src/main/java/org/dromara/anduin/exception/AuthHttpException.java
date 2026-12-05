package org.dromara.anduin.exception;

import java.io.Serial;

public class AuthHttpException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 4866484377036757564L;

    public AuthHttpException(Throwable cause) {
        super(cause);
    }

    public AuthHttpException(String message) {
        super(message);
    }

    public AuthHttpException(String message, Throwable cause) {
        super(message, cause);
    }
}
