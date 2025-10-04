package com.example.microserviceOne.controller;

import com.example.microserviceOne.service.ProducerService;
import com.example.microserviceOne.model.Order;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/publish")
public class ProducerController {
    private final ProducerService producerService;

    public ProducerController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    public ResponseEntity<String> publish(@RequestBody Order order) throws JsonProcessingException {

        //Order order1 = new Order(true, false);
        Map<String, Boolean> orderMap = new HashMap<>();
        orderMap.put("isNeedsJob", order.isNeedsJob());  // You can associate any Boolean value with this Order
        orderMap.put("isHasJob", order.isHasJob());
        producerService.sendMessage(orderMap);
        return ResponseEntity.ok("Message sent: " + orderMap);
    }
}

