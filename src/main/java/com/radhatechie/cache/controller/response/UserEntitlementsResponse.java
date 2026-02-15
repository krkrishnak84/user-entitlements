package com.radhatechie.cache.controller.response;


import com.radhatechie.cache.entity.UserEntitlements;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class UserEntitlementsResponse {

    private int userId;

    private String name;

    private  List<String> capabilities;

    private Long totalNumberOfUsers;

//    public UserEntitlementsResponse(UserEntitlements userEntitlements) {
//        this.userId =  userEntitlements.getUserId();
//        this.name = userEntitlements.getName();
//        this.capabilities = userEntitlements.getCapabilities();
//    }

}
