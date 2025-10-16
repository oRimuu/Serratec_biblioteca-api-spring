package org.serratec.biblioteca.exception;

public class LivroNotFoundException extends RuntimeException {

    public LivroNotFoundException(String mensagem) {
        super(mensagem);
    }
}
