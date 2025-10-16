package org.serratec.biblioteca.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(LivroNotFoundException.class)
    public ResponseEntity<ErroResposta> handleLivroNotFound(LivroNotFoundException ex) {
        ErroResposta erro = new ErroResposta();
        erro.setMensagem(ex.getMessage());
        erro.setErro(HttpStatus.NOT_FOUND.toString());
        return new ResponseEntity<>(erro, HttpStatus.NOT_FOUND);
    }
}
