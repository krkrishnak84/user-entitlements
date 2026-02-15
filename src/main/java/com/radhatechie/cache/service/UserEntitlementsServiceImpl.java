package com.radhatechie.cache.service;

import com.radhatechie.cache.controller.request.UserEntitlementsRequest;
import com.radhatechie.cache.controller.response.UserEntitlementsResponse;
import com.radhatechie.cache.entity.UserEntitlements;
import com.radhatechie.cache.exception.UserIDNotFoundException;
import com.radhatechie.cache.repository.UserEntitlementsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Slf4j
public class UserEntitlementsServiceImpl implements UserEntitlementService{

    private final UserEntitlementsRepository userEntitlementsRepository;

    @Override
    @Cacheable(value = "listOfAllUserEntitlements")
    public Map<Integer, UserEntitlementsResponse> findAll(Integer start, Integer limit) {
        log.info("Cache Miss: Hit Database to get all the user entitlements");

        Page<UserEntitlements> listOfAllUserEntitlements = userEntitlementsRepository.findAll(PageRequest.of(start, limit));
        long totalElements = listOfAllUserEntitlements.getTotalElements();

        return listOfAllUserEntitlements
                .stream().map(userEntitlements -> UserEntitlementsResponse.builder()
                        .totalNumberOfUsers(totalElements)
                        .userId(userEntitlements.getUserId())
                        .name(userEntitlements.getName())
                        .capabilities(userEntitlements.getCapabilities())
                        .build())
                .collect(Collectors.toMap(UserEntitlementsResponse::getUserId, userEntitlementsResponse -> userEntitlementsResponse));
    }

    @Override
    @Cacheable(value= "userEntitlements", key = "#id")
    public UserEntitlementsResponse findById(Integer id) {

        log.info("Cache Miss: Hit Database to get the user entitlements for the User ID {} ", id);

        UserEntitlements userEntitlements = userEntitlementsRepository.findById(id).orElseThrow(UserIDNotFoundException::new);

        return UserEntitlementsResponse.builder()
                .userId(userEntitlements.getUserId())
                .name(userEntitlements.getName())
                .capabilities(userEntitlements.getCapabilities())
                .build();
    }

    @Override
    public UserEntitlementsResponse findByName(String name) {
        return null;
    }

    @Override
    public UserEntitlementsResponse save(UserEntitlementsRequest userEntitlementsRequest) {

        UserEntitlements userEntitlements = new UserEntitlements();
        userEntitlements.setUserId(userEntitlementsRequest.getUserId());
        userEntitlements.setName(userEntitlementsRequest.getName());
        userEntitlements.setCapabilities(userEntitlementsRequest.getCapabilities());
        userEntitlementsRepository.save(userEntitlements);

        return UserEntitlementsResponse.builder()
                .userId(userEntitlements.getUserId())
                .name(userEntitlements.getName())
                .capabilities(userEntitlements.getCapabilities())
                .build();

    }
}
