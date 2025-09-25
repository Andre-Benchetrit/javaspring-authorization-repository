package com.example.javaspring_authorization_repository.exceptions;

public class RecursoNaoEncontradoException extends RuntimeException {
    public RecursoNaoEncontradoException (String mensagem){
        super(mensagem);
    }
}
    