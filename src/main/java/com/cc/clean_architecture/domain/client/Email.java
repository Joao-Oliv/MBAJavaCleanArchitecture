package br.joaodorta.clean_architecture.domain.client;

import java.util.Objects;

public record Email(String value) {
        
    public Email {
        this.validate();
    }

    public void validate() {

        Objects.requireNonNull(value, "Email é obrigatório");
        
        if (!value.contains("@") || !value.contains(".")){
            throw new IllegalArgumentException("E-mail invalido");
        }
    }

}
