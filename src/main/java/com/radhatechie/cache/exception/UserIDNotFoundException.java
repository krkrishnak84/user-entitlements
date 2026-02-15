package com.radhatechie.cache.exception;

import com.radhatechie.cache.repository.UserEntitlementsRepository;

public class UserIDNotFoundException extends IllegalStateException {
    public UserIDNotFoundException() {

    }
    public UserIDNotFoundException(String message) {
        super(message);
    }
}
