package com.radhatechie.cache.controller.request;

import lombok.Data;

import java.util.List;

@Data
public class UserEntitlementsRequest {

    private int userId;

    private String name;

    private List<String> capabilities;
}
