package br.joaodorta.clean_architecture.domain.client;

import java.util.Objects;
import java.util.UUID;

public class ClientEntity {
    
    private final UUID  id;
    private String      name;
    private Email       email;
    private boolean     active;

    public ClientEntity(UUID id, String name, Email email) {
        this.id     = UUID.randomUUID();
        this.name   = name;
        this.email  = email;
        this.active = true;
        this.validate(); 
    }

    public void validate() {
        Objects.requireNonNull(name, "Name cannot be null");
    }

    public void activate() {
        this.active  = true;
    }

    public void deactivate() {
        this.active = false;
    }



}
