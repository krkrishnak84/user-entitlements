package com.radhatechie.cache.service;

import com.radhatechie.cache.controller.request.UserEntitlementsRequest;
import com.radhatechie.cache.controller.response.UserEntitlementsResponse;
import com.radhatechie.cache.entity.UserEntitlements;

import java.util.List;
import java.util.Map;

public interface UserEntitlementService {

    public Map<Integer, UserEntitlementsResponse> findAll(Integer start, Integer limit);
    public UserEntitlementsResponse findById(Integer id);
    public UserEntitlementsResponse findByName(String name);
    public UserEntitlementsResponse save(UserEntitlementsRequest userEntitlementsRequest);

}
