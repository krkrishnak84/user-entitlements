package com.radhatechie.cache.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@Entity
@Table (name = "USER_ENTITLEMENTS")
@EqualsAndHashCode(of = "userId")
public class UserEntitlements {

    @Id
    private Integer userId;

    private String name;

    private List<String> capabilities;

}
