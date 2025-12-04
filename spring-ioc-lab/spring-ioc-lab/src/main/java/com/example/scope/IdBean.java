package com.example.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope("singleton") // Start with singleton
public class IdBean {
    private final String id = UUID.randomUUID().toString();

    public String getId() {
        return id;
    }
}