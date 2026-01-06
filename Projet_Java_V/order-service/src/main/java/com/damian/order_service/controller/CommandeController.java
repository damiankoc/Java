package com.damian.order_service.controller;

import com.damian.order_service.dto.*;
import com.damian.order_service.service.CommandeService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class CommandeController {

    private final CommandeService commandeService;

    // CREATE ORDER
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderDto createOrder(@RequestBody CreateOrderRequest request) {
        return commandeService.createOrder(request);
    }

    // ADD LINE
    @PostMapping("/{id}/lines")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderLineDto addOrderLine(
            @PathVariable Long id,
            @RequestBody AddOrderLineRequest request
    ) {
        return commandeService.addOrderLine(id, request);
    }

    // GET ORDER DETAILS
    @GetMapping("/{id}")
    public OrderDto getOrder(@PathVariable Long id) {
        return commandeService.getOrder(id);
    }

    // GET ALL ORDERS
    @GetMapping
    public Page<OrderDto> getAllOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return commandeService.getAllOrders(PageRequest.of(page, size));
    }
}
