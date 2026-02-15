package com.radhatechie.cache.repository;

import com.radhatechie.cache.entity.UserEntitlements;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserEntitlementsRepository extends JpaRepository<UserEntitlements, Integer> {

}
