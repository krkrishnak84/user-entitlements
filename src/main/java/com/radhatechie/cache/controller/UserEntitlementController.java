package com.radhatechie.cache.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.radhatechie.cache.controller.request.UserEntitlementsRequest;
import com.radhatechie.cache.controller.response.UserEntitlementsResponse;
import com.radhatechie.cache.service.UserEntitlementService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Slf4j
public class UserEntitlementController {


    private final UserEntitlementService userEntitlementService;


    @PostMapping("/entitlements")
    public ResponseEntity<UserEntitlementsResponse> saveUserEntitlements(@RequestBody UserEntitlementsRequest userEntitlementsRequest) {
        return ResponseEntity.ok().body(userEntitlementService.save(userEntitlementsRequest));
    }

    @GetMapping("/userId")
    public ResponseEntity<UserEntitlementsResponse> getUserEntitlements(@RequestParam Integer userId) {
        return ResponseEntity.ok().body(userEntitlementService.findById(userId));
    }

    @GetMapping("/getAllUserEntitlements")
    @SneakyThrows
    public ResponseEntity<Map<Integer, UserEntitlementsResponse>> getAllUserEntitlements(@RequestParam(required = false) Integer start,
                                                                                         @RequestParam(required = false) Integer limit) {

        Map<Integer, UserEntitlementsResponse> mapOfUserEntitlements = userEntitlementService.findAll(start, limit);

        ObjectMapper objectMapper = new ObjectMapper();
        byte[] jsonBytes = objectMapper.writeValueAsBytes(mapOfUserEntitlements);

        log.info("JSON Size in Bytes : {}",  jsonBytes.length);
        log.info("JSON Size in KB : {}",  jsonBytes.length / 1024.0);

        return ResponseEntity.ok().body(userEntitlementService.findAll(start, limit));
    }


}
