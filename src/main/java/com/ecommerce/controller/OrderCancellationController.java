
package com.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;

import com.ecommerce.dto.*;
import com.ecommerce.service.CancellationService;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderCancellationController {

    private final CancellationService service;

    public OrderCancellationController(CancellationService service) {
        this.service = service;
    }

    @PostMapping("/{orderId}/cancel")
    public ResponseEntity<CancellationResponse> cancel(
            @PathVariable String orderId,
            @Valid @RequestBody CancellationRequest request) {

        request.setOrderId(orderId);
        return ResponseEntity.accepted().body(service.cancelOrder(request));
    }
}
