package com.example.scope;

import org.springframework.stereotype.Service;

@Service
public class ServiceB {

    private final IdBean idBean;

    // Constructor injection
    public ServiceB(IdBean idBean) {
        this.idBean = idBean;
    }

    public String getId() {
        return "ServiceB: " + idBean.getId();
    }
}