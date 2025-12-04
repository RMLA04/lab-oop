package com.example.scope;

import org.springframework.stereotype.Service;

@Service
public class ServiceA {
    private final IdBean idBean;

    public ServiceA(IdBean idBean) {
        this.idBean = idBean;
    }

    public String getId() {
        return "ServiceA: " + idBean.getId();
    }
}